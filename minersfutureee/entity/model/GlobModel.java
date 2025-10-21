package minersfutureee.entity.model;

import software.bernie.geckolib.model.GeoModel;

import net.minecraft.resources.ResourceLocation;

import minersfutureee.entity.GlobEntity;

public class GlobModel extends GeoModel<GlobEntity> {
	@Override
	public ResourceLocation getAnimationResource(GlobEntity entity) {
		return new ResourceLocation("miners_future", "animations/glob.animation.json");
	}

	@Override
	public ResourceLocation getModelResource(GlobEntity entity) {
		return new ResourceLocation("miners_future", "geo/glob.geo.json");
	}

	@Override
	public ResourceLocation getTextureResource(GlobEntity entity) {
		return new ResourceLocation("miners_future", "textures/entities/" + entity.getTexture() + ".png");
	}

}
