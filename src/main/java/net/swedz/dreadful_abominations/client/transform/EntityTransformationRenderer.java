package net.swedz.dreadful_abominations.client.transform;

import com.google.common.collect.BiMap;
import com.google.common.collect.HashBiMap;
import com.mojang.math.Axis;
import net.minecraft.client.Minecraft;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ambient.Bat;
import net.minecraft.world.entity.player.Player;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RenderNameTagEvent;
import net.neoforged.neoforge.client.event.RenderPlayerEvent;
import net.neoforged.neoforge.common.util.TriState;
import net.neoforged.neoforge.event.entity.EntityLeaveLevelEvent;
import net.swedz.dreadful_abominations.DAAttachments;
import net.swedz.dreadful_abominations.DreadfulAbominations;

@EventBusSubscriber(modid = DreadfulAbominations.ID, value = Dist.CLIENT)
public final class EntityTransformationRenderer
{
	private static final BiMap<Player, Entity> FAKE_ENTITIES = HashBiMap.create();
	
	private static final ResourceLocation FAKE_ENTITY_SCALE = DreadfulAbominations.id("fake_entity_scale");
	
	@SubscribeEvent
	private static void onRemoveEntity(EntityLeaveLevelEvent event)
	{
		if(event.getEntity() instanceof Player player)
		{
			FAKE_ENTITIES.remove(player);
		}
	}
	
	@SubscribeEvent
	private static void onPrePlayerRender(RenderPlayerEvent.Pre event)
	{
		var minecraft = Minecraft.getInstance();
		var player = minecraft.player;
		
		if(!player.hasData(DAAttachments.TRANSFORMATION))
		{
			FAKE_ENTITIES.remove(player);
			return;
		}
		
		event.setCanceled(true);
		
		var entity = FAKE_ENTITIES.get(player);
		if(entity == null)
		{
			var entityTypeId = player.getData(DAAttachments.TRANSFORMATION);
			var type = BuiltInRegistries.ENTITY_TYPE.get(entityTypeId);
			entity = type.create(minecraft.level);
			FAKE_ENTITIES.put(player, entity);
		}
		
		entity.setPosRaw(player.getX(), player.getY(), player.getZ());
		entity.setBoundingBox(player.getBoundingBox());
		entity.tickCount = player.tickCount;
		entity.setRemainingFireTicks(player.getRemainingFireTicks());
		if(entity instanceof LivingEntity livingEntity)
		{
			livingEntity.yBodyRotO = player.yHeadRotO;
			livingEntity.yBodyRot = player.yHeadRot;
			livingEntity.yHeadRotO = player.yHeadRotO;
			livingEntity.yHeadRot = player.yHeadRot;
			livingEntity.deathTime = player.deathTime;
			livingEntity.hurtTime = player.hurtTime;
		}
		if(entity instanceof Bat bat)
		{
			// TODO handle scale of the bat relative to the player
			/*var scaleAttribute = bat.getAttribute(Attributes.SCALE);
			var scaleModifier = scaleAttribute.getModifier(FAKE_ENTITY_SCALE);
			if(scaleModifier == null)
			{
				scaleModifier = new AttributeModifier(FAKE_ENTITY_SCALE, 2 * player.getScale(), AttributeModifier.Operation.ADD_MULTIPLIED_BASE);
				scaleAttribute.addTransientModifier(scaleModifier);
			}
			else
			{
			
			}*/
			
			if(player.onGround())
			{
				bat.flyAnimationState.stop();
				bat.restAnimationState.startIfStopped(entity.tickCount);
			}
			else
			{
				bat.flyAnimationState.startIfStopped(entity.tickCount);
				bat.restAnimationState.stop();
			}
		}
		
		var pose = event.getPoseStack();
		
		if(entity instanceof Bat bat && player.onGround())
		{
			pose.pushPose();
			pose.translate(0, entity.getBbHeight(), 0);
			pose.mulPose(Axis.XP.rotationDegrees(180));
			bat.yBodyRotO = -bat.yBodyRotO;
			bat.yBodyRot = -bat.yBodyRot;
			bat.yHeadRotO = -bat.yHeadRotO;
			bat.yHeadRot = -bat.yHeadRot;
		}
		minecraft.getEntityRenderDispatcher().render(
				entity,
				0,
				0,
				0,
				0,
				event.getPartialTick(),
				pose,
				event.getMultiBufferSource(),
				event.getPackedLight()
		);
		if(entity instanceof Bat && player.onGround())
		{
			pose.popPose();
		}
	}
	
	@SubscribeEvent
	private static void onRenderNameTag(RenderNameTagEvent event)
	{
		if(event.getEntity() instanceof Bat entity &&
		   FAKE_ENTITIES.containsValue(entity))
		{
			var clientPlayer = Minecraft.getInstance().player;
			var transformedPlayer = FAKE_ENTITIES.inverse().get(entity);
			if(transformedPlayer != clientPlayer)
			{
				event.setCanRender(TriState.TRUE);
				event.setContent(transformedPlayer.getName());
			}
		}
	}
}
