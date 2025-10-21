
/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package minersfutureee.init;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.network.chat.Component;
import net.minecraft.core.registries.Registries;

import minersfutureee.MinersFutureMod;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD)
public class MinersFutureModTabs {
	public static final DeferredRegister<CreativeModeTab> REGISTRY = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MinersFutureMod.MODID);
	public static final RegistryObject<CreativeModeTab> MFUTURE = REGISTRY.register("mfuture",
			() -> CreativeModeTab.builder().title(Component.translatable("item_group.miners_future.mfuture")).icon(() -> new ItemStack(MinersFutureModItems.GEARS.get())).displayItems((parameters, tabData) -> {
				tabData.accept(MinersFutureModItems.TITANIUMORE.get());
				tabData.accept(MinersFutureModBlocks.TITANIUMOREBLOCK.get().asItem());
				tabData.accept(MinersFutureModItems.ROBOTY.get());
				tabData.accept(MinersFutureModItems.TITANIUM_INGOT.get());
				tabData.accept(MinersFutureModItems.BOMB.get());
				tabData.accept(MinersFutureModItems.DRILL_MACHINEITEM.get());
				tabData.accept(MinersFutureModItems.DRILL.get());
				tabData.accept(MinersFutureModItems.PORTAL_GUN.get());
				tabData.accept(MinersFutureModItems.VOID_WORM_SPAWN_EGG.get());
				tabData.accept(MinersFutureModBlocks.VOID_STONE.get().asItem());
				tabData.accept(MinersFutureModItems.LAUNCHERRR.get());
				tabData.accept(MinersFutureModBlocks.TITANIUM_DEEPSLATE_ORE_BLOCK.get().asItem());
				tabData.accept(MinersFutureModItems.WORM.get());
				tabData.accept(MinersFutureModItems.BOMB_PICKAXE.get());
				tabData.accept(MinersFutureModBlocks.LAZERRRR.get().asItem());
				tabData.accept(MinersFutureModItems.GLOB_SPAWN_EGG.get());
			}).withSearchBar().build());

	@SubscribeEvent
	public static void buildTabContentsVanilla(BuildCreativeModeTabContentsEvent tabData) {
		if (tabData.getTabKey() == CreativeModeTabs.INGREDIENTS) {
			tabData.accept(MinersFutureModItems.TITANIUMORE.get());
			tabData.accept(MinersFutureModItems.TITANIUM_INGOT.get());
			tabData.accept(MinersFutureModItems.VOID_BOTTLE.get());
			tabData.accept(MinersFutureModItems.BOTTLE.get());
			tabData.accept(MinersFutureModItems.GEARS.get());
			tabData.accept(MinersFutureModItems.DRILLE.get());
			tabData.accept(MinersFutureModItems.WHEEL.get());
		} else if (tabData.getTabKey() == CreativeModeTabs.NATURAL_BLOCKS) {
			tabData.accept(MinersFutureModBlocks.TITANIUMOREBLOCK.get().asItem());
			tabData.accept(MinersFutureModBlocks.VOID_STONE.get().asItem());
			tabData.accept(MinersFutureModBlocks.TITANIUM_DEEPSLATE_ORE_BLOCK.get().asItem());
		} else if (tabData.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES) {
			tabData.accept(MinersFutureModItems.ROBOTY.get());
			tabData.accept(MinersFutureModItems.BOMB.get());
			tabData.accept(MinersFutureModItems.DRILL_MACHINEITEM.get());
			tabData.accept(MinersFutureModItems.DRILL.get());
			tabData.accept(MinersFutureModItems.PORTAL_GUN.get());
			tabData.accept(MinersFutureModItems.BOMB_PICKAXE.get());
		} else if (tabData.getTabKey() == CreativeModeTabs.SPAWN_EGGS) {
			tabData.accept(MinersFutureModItems.VOID_WORM_SPAWN_EGG.get());
			tabData.accept(MinersFutureModItems.GLOB_SPAWN_EGG.get());
		} else if (tabData.getTabKey() == CreativeModeTabs.COMBAT) {
			tabData.accept(MinersFutureModItems.LAUNCHERRR.get());
		} else if (tabData.getTabKey() == CreativeModeTabs.FOOD_AND_DRINKS) {
			tabData.accept(MinersFutureModItems.WORM.get());
		} else if (tabData.getTabKey() == CreativeModeTabs.FUNCTIONAL_BLOCKS) {
			tabData.accept(MinersFutureModBlocks.LAZERRRR.get().asItem());
		}
	}
}
