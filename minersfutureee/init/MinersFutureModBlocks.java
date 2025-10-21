
/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package minersfutureee.init;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;

import net.minecraft.world.level.block.Block;

import minersfutureee.block.VoidSTONEBlock;
import minersfutureee.block.TitaniumoreblockBlock;
import minersfutureee.block.TitaniumDeepslateOreBlockBlock;
import minersfutureee.block.LazerrrrBlock;

import minersfutureee.MinersFutureMod;

public class MinersFutureModBlocks {
	public static final DeferredRegister<Block> REGISTRY = DeferredRegister.create(ForgeRegistries.BLOCKS, MinersFutureMod.MODID);
	public static final RegistryObject<Block> TITANIUMOREBLOCK = REGISTRY.register("titaniumoreblock", () -> new TitaniumoreblockBlock());
	public static final RegistryObject<Block> VOID_STONE = REGISTRY.register("void_stone", () -> new VoidSTONEBlock());
	public static final RegistryObject<Block> TITANIUM_DEEPSLATE_ORE_BLOCK = REGISTRY.register("titanium_deepslate_ore_block", () -> new TitaniumDeepslateOreBlockBlock());
	public static final RegistryObject<Block> LAZERRRR = REGISTRY.register("lazerrrr", () -> new LazerrrrBlock());
	// Start of user code block custom blocks
	// End of user code block custom blocks
}
