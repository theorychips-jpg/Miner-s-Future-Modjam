package minersfutureee.entity.model;

import software.bernie.geckolib.model.GeoModel;

import net.minecraft.resources.ResourceLocation;

import minersfutureee.entity.VoidWormEntity;

public class VoidWormModel extends GeoModel<VoidWormEntity> {
	@Override
	public ResourceLocation getAnimationResource(VoidWormEntity entity) {
		return new ResourceLocation("miners_future", "animations/parasite.animation.json");
	}

	@Override
	public ResourceLocation getModelResource(VoidWormEntity entity) {
		return new ResourceLocation("miners_future", "geo/parasite.geo.json");
	}

	@Override
	public ResourceLocation getTextureResource(VoidWormEntity entity) {
		return new ResourceLocation("miners_future", "textures/entities/" + entity.getTexture() + ".png");
	}

}
