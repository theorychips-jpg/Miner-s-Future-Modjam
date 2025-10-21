package minersfutureee.entity.model;

import software.bernie.geckolib.model.GeoModel;

import net.minecraft.resources.ResourceLocation;

import minersfutureee.entity.LazerBallEntity;

public class LazerBallModel extends GeoModel<LazerBallEntity> {
	@Override
	public ResourceLocation getAnimationResource(LazerBallEntity entity) {
		return new ResourceLocation("miners_future", "animations/22tubela231zer.animation.json");
	}

	@Override
	public ResourceLocation getModelResource(LazerBallEntity entity) {
		return new ResourceLocation("miners_future", "geo/22tubela231zer.geo.json");
	}

	@Override
	public ResourceLocation getTextureResource(LazerBallEntity entity) {
		return new ResourceLocation("miners_future", "textures/entities/" + entity.getTexture() + ".png");
	}

}
