
/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package minersfutureee.init;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.api.distmarker.Dist;

import net.minecraft.client.renderer.entity.ThrownItemRenderer;

import minersfutureee.client.renderer.VoidWormRenderer;
import minersfutureee.client.renderer.VoidPortalRenderer;
import minersfutureee.client.renderer.LazerBallRenderer;
import minersfutureee.client.renderer.GlobRenderer;
import minersfutureee.client.renderer.DrillMachineRenderer;
import minersfutureee.client.renderer.DrillBotRenderer;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class MinersFutureModEntityRenderers {
	@SubscribeEvent
	public static void registerEntityRenderers(EntityRenderersEvent.RegisterRenderers event) {
		event.registerEntityRenderer(MinersFutureModEntities.DRILL_BOT.get(), DrillBotRenderer::new);
		event.registerEntityRenderer(MinersFutureModEntities.ACTIVE_BOMB.get(), ThrownItemRenderer::new);
		event.registerEntityRenderer(MinersFutureModEntities.DRILL_MACHINE.get(), DrillMachineRenderer::new);
		event.registerEntityRenderer(MinersFutureModEntities.VOID_PORTAL.get(), VoidPortalRenderer::new);
		event.registerEntityRenderer(MinersFutureModEntities.PORTAL.get(), ThrownItemRenderer::new);
		event.registerEntityRenderer(MinersFutureModEntities.VOID_WORM.get(), VoidWormRenderer::new);
		event.registerEntityRenderer(MinersFutureModEntities.BOMB_2.get(), ThrownItemRenderer::new);
		event.registerEntityRenderer(MinersFutureModEntities.ELECTRICITY.get(), ThrownItemRenderer::new);
		event.registerEntityRenderer(MinersFutureModEntities.LAZER_BALL.get(), LazerBallRenderer::new);
		event.registerEntityRenderer(MinersFutureModEntities.GLOB.get(), GlobRenderer::new);
	}
}
