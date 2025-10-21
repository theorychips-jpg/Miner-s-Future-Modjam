package minersfutureee.item.model;

import software.bernie.geckolib.model.GeoModel;

import net.minecraft.resources.ResourceLocation;

import minersfutureee.item.DrillItem;

public class DrillItemModel extends GeoModel<DrillItem> {
	@Override
	public ResourceLocation getAnimationResource(DrillItem animatable) {
		return new ResourceLocation("miners_future", "animations/machine_-_converted.animation.json");
	}

	@Override
	public ResourceLocation getModelResource(DrillItem animatable) {
		return new ResourceLocation("miners_future", "geo/machine_-_converted.geo.json");
	}

	@Override
	public ResourceLocation getTextureResource(DrillItem animatable) {
		return new ResourceLocation("miners_future", "textures/item/piercingdrill.png");
	}
}
