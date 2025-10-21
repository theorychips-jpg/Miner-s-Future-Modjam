package minersfutureee.entity.model;

import software.bernie.geckolib.model.GeoModel;

import net.minecraft.resources.ResourceLocation;

import minersfutureee.entity.DrillMachineEntity;

public class DrillMachineModel extends GeoModel<DrillMachineEntity> {
	@Override
	public ResourceLocation getAnimationResource(DrillMachineEntity entity) {
		return new ResourceLocation("miners_future", "animations/drill_machine.animation.json");
	}

	@Override
	public ResourceLocation getModelResource(DrillMachineEntity entity) {
		return new ResourceLocation("miners_future", "geo/drill_machine.geo.json");
	}

	@Override
	public ResourceLocation getTextureResource(DrillMachineEntity entity) {
		return new ResourceLocation("miners_future", "textures/entities/" + entity.getTexture() + ".png");
	}

}
