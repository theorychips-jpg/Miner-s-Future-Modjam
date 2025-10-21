
/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package minersfutureee.init;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;

import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Entity;

import minersfutureee.entity.VoidWormEntity;
import minersfutureee.entity.VoidPortalEntity;
import minersfutureee.entity.PortalEntity;
import minersfutureee.entity.LazerBallEntity;
import minersfutureee.entity.GlobEntity;
import minersfutureee.entity.ElectricityEntity;
import minersfutureee.entity.DrillMachineEntity;
import minersfutureee.entity.DrillBotEntity;
import minersfutureee.entity.Bomb2Entity;
import minersfutureee.entity.ActiveBombEntity;

import minersfutureee.MinersFutureMod;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD)
public class MinersFutureModEntities {
	public static final DeferredRegister<EntityType<?>> REGISTRY = DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, MinersFutureMod.MODID);
	public static final RegistryObject<EntityType<DrillBotEntity>> DRILL_BOT = register("drill_bot",
			EntityType.Builder.<DrillBotEntity>of(DrillBotEntity::new, MobCategory.MISC).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(DrillBotEntity::new).fireImmune().sized(0.6f, 1.8f));
	public static final RegistryObject<EntityType<ActiveBombEntity>> ACTIVE_BOMB = register("active_bomb",
			EntityType.Builder.<ActiveBombEntity>of(ActiveBombEntity::new, MobCategory.MISC).setCustomClientFactory(ActiveBombEntity::new).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
	public static final RegistryObject<EntityType<DrillMachineEntity>> DRILL_MACHINE = register("drill_machine",
			EntityType.Builder.<DrillMachineEntity>of(DrillMachineEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(DrillMachineEntity::new)

					.sized(0.5f, 0.56f));
	public static final RegistryObject<EntityType<VoidPortalEntity>> VOID_PORTAL = register("void_portal", EntityType.Builder.<VoidPortalEntity>of(VoidPortalEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64)
			.setUpdateInterval(3).setCustomClientFactory(VoidPortalEntity::new).fireImmune().sized(1f, 0.5f));
	public static final RegistryObject<EntityType<PortalEntity>> PORTAL = register("portal",
			EntityType.Builder.<PortalEntity>of(PortalEntity::new, MobCategory.MISC).setCustomClientFactory(PortalEntity::new).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
	public static final RegistryObject<EntityType<VoidWormEntity>> VOID_WORM = register("void_worm",
			EntityType.Builder.<VoidWormEntity>of(VoidWormEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(VoidWormEntity::new)

					.sized(0.6f, 1.8f));
	public static final RegistryObject<EntityType<Bomb2Entity>> BOMB_2 = register("bomb_2",
			EntityType.Builder.<Bomb2Entity>of(Bomb2Entity::new, MobCategory.MISC).setCustomClientFactory(Bomb2Entity::new).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
	public static final RegistryObject<EntityType<ElectricityEntity>> ELECTRICITY = register("electricity",
			EntityType.Builder.<ElectricityEntity>of(ElectricityEntity::new, MobCategory.MISC).setCustomClientFactory(ElectricityEntity::new).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
	public static final RegistryObject<EntityType<LazerBallEntity>> LAZER_BALL = register("lazer_ball", EntityType.Builder.<LazerBallEntity>of(LazerBallEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64)
			.setUpdateInterval(3).setCustomClientFactory(LazerBallEntity::new).fireImmune().sized(0.6f, 0.5f));
	public static final RegistryObject<EntityType<GlobEntity>> GLOB = register("glob",
			EntityType.Builder.<GlobEntity>of(GlobEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(GlobEntity::new)

					.sized(0.6f, 0.6f));

	// Start of user code block custom entities
	// End of user code block custom entities
	private static <T extends Entity> RegistryObject<EntityType<T>> register(String registryname, EntityType.Builder<T> entityTypeBuilder) {
		return REGISTRY.register(registryname, () -> (EntityType<T>) entityTypeBuilder.build(registryname));
	}

	@SubscribeEvent
	public static void init(FMLCommonSetupEvent event) {
		event.enqueueWork(() -> {
			DrillBotEntity.init();
			DrillMachineEntity.init();
			VoidPortalEntity.init();
			VoidWormEntity.init();
			LazerBallEntity.init();
			GlobEntity.init();
		});
	}

	@SubscribeEvent
	public static void registerAttributes(EntityAttributeCreationEvent event) {
		event.put(DRILL_BOT.get(), DrillBotEntity.createAttributes().build());
		event.put(DRILL_MACHINE.get(), DrillMachineEntity.createAttributes().build());
		event.put(VOID_PORTAL.get(), VoidPortalEntity.createAttributes().build());
		event.put(VOID_WORM.get(), VoidWormEntity.createAttributes().build());
		event.put(LAZER_BALL.get(), LazerBallEntity.createAttributes().build());
		event.put(GLOB.get(), GlobEntity.createAttributes().build());
	}
}
