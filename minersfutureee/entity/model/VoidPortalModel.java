package minersfutureee.entity.model;

import software.bernie.geckolib.model.GeoModel;

import net.minecraft.resources.ResourceLocation;

import minersfutureee.entity.VoidPortalEntity;

public class VoidPortalModel extends GeoModel<VoidPortalEntity> {
	@Override
	public ResourceLocation getAnimationResource(VoidPortalEntity entity) {
		return new ResourceLocation("miners_future", "animations/real_portal_-_converted.animation.json");
	}

	@Override
	public ResourceLocation getModelResource(VoidPortalEntity entity) {
		return new ResourceLocation("miners_future", "geo/real_portal_-_converted.geo.json");
	}

	@Override
	public ResourceLocation getTextureResource(VoidPortalEntity entity) {
		return new ResourceLocation("miners_future", "textures/entities/" + entity.getTexture() + ".png");
	}

}
