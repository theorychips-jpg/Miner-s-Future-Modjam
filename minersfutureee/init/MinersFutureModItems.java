
/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package minersfutureee.init;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.common.ForgeSpawnEggItem;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.BlockItem;

import minersfutureee.item.WormItem;
import minersfutureee.item.WheelItem;
import minersfutureee.item.VoidBottleItem;
import minersfutureee.item.TitaniumoreItem;
import minersfutureee.item.TitaniumIngotItem;
import minersfutureee.item.RobotyItem;
import minersfutureee.item.PortalVoidNoUseItem;
import minersfutureee.item.PortalGunItem;
import minersfutureee.item.NoUseItem;
import minersfutureee.item.LauncherrrItem;
import minersfutureee.item.IgniteBombItem;
import minersfutureee.item.GearsItem;
import minersfutureee.item.DrilleItem;
import minersfutureee.item.DrillMachineitemItem;
import minersfutureee.item.DrillItem;
import minersfutureee.item.BottleItem;
import minersfutureee.item.BombPickaxeItem;
import minersfutureee.item.BombItem;

import minersfutureee.MinersFutureMod;

public class MinersFutureModItems {
	public static final DeferredRegister<Item> REGISTRY = DeferredRegister.create(ForgeRegistries.ITEMS, MinersFutureMod.MODID);
	public static final RegistryObject<Item> TITANIUMORE = REGISTRY.register("titaniumore", () -> new TitaniumoreItem());
	public static final RegistryObject<Item> TITANIUMOREBLOCK = block(MinersFutureModBlocks.TITANIUMOREBLOCK);
	public static final RegistryObject<Item> ROBOTY = REGISTRY.register("roboty", () -> new RobotyItem());
	public static final RegistryObject<Item> TITANIUM_INGOT = REGISTRY.register("titanium_ingot", () -> new TitaniumIngotItem());
	public static final RegistryObject<Item> IGNITE_BOMB = REGISTRY.register("ignite_bomb", () -> new IgniteBombItem());
	public static final RegistryObject<Item> BOMB = REGISTRY.register("bomb", () -> new BombItem());
	public static final RegistryObject<Item> DRILL_MACHINEITEM = REGISTRY.register("drill_machineitem", () -> new DrillMachineitemItem());
	public static final RegistryObject<Item> DRILL = REGISTRY.register("drill", () -> new DrillItem());
	public static final RegistryObject<Item> PORTAL_GUN = REGISTRY.register("portal_gun", () -> new PortalGunItem());
	public static final RegistryObject<Item> VOID_WORM_SPAWN_EGG = REGISTRY.register("void_worm_spawn_egg", () -> new ForgeSpawnEggItem(MinersFutureModEntities.VOID_WORM, -16777216, -26215, new Item.Properties()));
	public static final RegistryObject<Item> VOID_STONE = block(MinersFutureModBlocks.VOID_STONE);
	public static final RegistryObject<Item> PORTAL_VOID_NO_USE = REGISTRY.register("portal_void_no_use", () -> new PortalVoidNoUseItem());
	public static final RegistryObject<Item> LAUNCHERRR = REGISTRY.register("launcherrr", () -> new LauncherrrItem());
	public static final RegistryObject<Item> TITANIUM_DEEPSLATE_ORE_BLOCK = block(MinersFutureModBlocks.TITANIUM_DEEPSLATE_ORE_BLOCK);
	public static final RegistryObject<Item> VOID_BOTTLE = REGISTRY.register("void_bottle", () -> new VoidBottleItem());
	public static final RegistryObject<Item> BOTTLE = REGISTRY.register("bottle", () -> new BottleItem());
	public static final RegistryObject<Item> GEARS = REGISTRY.register("gears", () -> new GearsItem());
	public static final RegistryObject<Item> DRILLE = REGISTRY.register("drille", () -> new DrilleItem());
	public static final RegistryObject<Item> WHEEL = REGISTRY.register("wheel", () -> new WheelItem());
	public static final RegistryObject<Item> WORM = REGISTRY.register("worm", () -> new WormItem());
	public static final RegistryObject<Item> BOMB_PICKAXE = REGISTRY.register("bomb_pickaxe", () -> new BombPickaxeItem());
	public static final RegistryObject<Item> LAZERRRR = block(MinersFutureModBlocks.LAZERRRR);
	public static final RegistryObject<Item> NO_USE = REGISTRY.register("no_use", () -> new NoUseItem());
	public static final RegistryObject<Item> GLOB_SPAWN_EGG = REGISTRY.register("glob_spawn_egg", () -> new ForgeSpawnEggItem(MinersFutureModEntities.GLOB, -14474701, -15921890, new Item.Properties()));

	// Start of user code block custom items
	// End of user code block custom items
	private static RegistryObject<Item> block(RegistryObject<Block> block) {
		return REGISTRY.register(block.getId().getPath(), () -> new BlockItem(block.get(), new Item.Properties()));
	}
}
