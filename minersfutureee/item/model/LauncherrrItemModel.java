package minersfutureee.item.model;

import software.bernie.geckolib.model.GeoModel;

import net.minecraft.resources.ResourceLocation;

import minersfutureee.item.LauncherrrItem;

public class LauncherrrItemModel extends GeoModel<LauncherrrItem> {
	@Override
	public ResourceLocation getAnimationResource(LauncherrrItem animatable) {
		return new ResourceLocation("miners_future", "animations/launcher.animation.json");
	}

	@Override
	public ResourceLocation getModelResource(LauncherrrItem animatable) {
		return new ResourceLocation("miners_future", "geo/launcher.geo.json");
	}

	@Override
	public ResourceLocation getTextureResource(LauncherrrItem animatable) {
		return new ResourceLocation("miners_future", "textures/item/launcher.png");
	}
}
