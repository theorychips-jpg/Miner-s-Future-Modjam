package minersfutureee.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.Entity;

import minersfutureee.MinersFutureMod;

public class VoidPortalOnInitialEntitySpawnProcedure {
	public static void execute(LevelAccessor world, Entity entity) {
		if (entity == null)
			return;
		for (int index0 = 0; index0 < 1; index0++) {
			MinersFutureMod.queueServerWork(100, () -> {
				if (!entity.level().isClientSide())
					entity.discard();
			});
		}
	}
}
