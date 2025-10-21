package minersfutureee.item.model;

import software.bernie.geckolib.model.GeoModel;

import net.minecraft.resources.ResourceLocation;

import minersfutureee.item.PortalGunItem;

public class PortalGunItemModel extends GeoModel<PortalGunItem> {
	@Override
	public ResourceLocation getAnimationResource(PortalGunItem animatable) {
		return new ResourceLocation("miners_future", "animations/portal_gun.animation.json");
	}

	@Override
	public ResourceLocation getModelResource(PortalGunItem animatable) {
		return new ResourceLocation("miners_future", "geo/portal_gun.geo.json");
	}

	@Override
	public ResourceLocation getTextureResource(PortalGunItem animatable) {
		return new ResourceLocation("miners_future", "textures/item/23213.png");
	}
}
