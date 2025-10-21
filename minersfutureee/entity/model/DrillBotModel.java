package minersfutureee.entity.model;

import software.bernie.geckolib.model.GeoModel;

import net.minecraft.resources.ResourceLocation;

import minersfutureee.entity.DrillBotEntity;

public class DrillBotModel extends GeoModel<DrillBotEntity> {
	@Override
	public ResourceLocation getAnimationResource(DrillBotEntity entity) {
		return new ResourceLocation("miners_future", "animations/rob2ot.animation.json");
	}

	@Override
	public ResourceLocation getModelResource(DrillBotEntity entity) {
		return new ResourceLocation("miners_future", "geo/rob2ot.geo.json");
	}

	@Override
	public ResourceLocation getTextureResource(DrillBotEntity entity) {
		return new ResourceLocation("miners_future", "textures/entities/" + entity.getTexture() + ".png");
	}

}
