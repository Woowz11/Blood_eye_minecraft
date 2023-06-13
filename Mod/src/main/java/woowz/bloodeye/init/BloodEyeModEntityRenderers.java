
/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package woowz.bloodeye.init;

import woowz.bloodeye.client.renderer.MushketRenderer;
import woowz.bloodeye.client.renderer.DebugEntityRenderer;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.api.distmarker.Dist;

import net.minecraft.client.renderer.entity.ThrownItemRenderer;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class BloodEyeModEntityRenderers {
	@SubscribeEvent
	public static void registerEntityRenderers(EntityRenderersEvent.RegisterRenderers event) {
		event.registerEntityRenderer(BloodEyeModEntities.MUSKET.get(), MushketRenderer::new);
		event.registerEntityRenderer(BloodEyeModEntities.DYNAMITE_BOMB.get(), ThrownItemRenderer::new);
		event.registerEntityRenderer(BloodEyeModEntities.CANNONBALL_BOMB.get(), ThrownItemRenderer::new);
		event.registerEntityRenderer(BloodEyeModEntities.DEBUG_ENTITY.get(), DebugEntityRenderer::new);
	}
}
