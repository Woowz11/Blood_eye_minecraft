
/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package woowz.bloodeye.init;

import woowz.bloodeye.item.ScrambledeggItem;
import woowz.bloodeye.item.QuartzplateItem;
import woowz.bloodeye.item.CopperNuggetItem;
import woowz.bloodeye.item.ChickenfishsauceItem;
import woowz.bloodeye.BloodEyeMod;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.DoubleHighBlockItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.BlockItem;

public class BloodEyeModItems {
	public static final DeferredRegister<Item> REGISTRY = DeferredRegister.create(ForgeRegistries.ITEMS, BloodEyeMod.MODID);
	public static final RegistryObject<Item> MOSSY_BRICKS = block(BloodEyeModBlocks.MOSSY_BRICKS, CreativeModeTab.TAB_BUILDING_BLOCKS);
	public static final RegistryObject<Item> MOSSY_BRICKS_SLAB = block(BloodEyeModBlocks.MOSSY_BRICKS_SLAB, CreativeModeTab.TAB_BUILDING_BLOCKS);
	public static final RegistryObject<Item> MOSSY_BRICKS_STAIRS = block(BloodEyeModBlocks.MOSSY_BRICKS_STAIRS, CreativeModeTab.TAB_BUILDING_BLOCKS);
	public static final RegistryObject<Item> OBSIDIAN_BRICKS = block(BloodEyeModBlocks.OBSIDIAN_BRICKS, CreativeModeTab.TAB_BUILDING_BLOCKS);
	public static final RegistryObject<Item> OBSIDIAN_BRICKS_SLAB = block(BloodEyeModBlocks.OBSIDIAN_BRICKS_SLAB, CreativeModeTab.TAB_BUILDING_BLOCKS);
	public static final RegistryObject<Item> OBSIDIAN_BRICKS_STAIRS = block(BloodEyeModBlocks.OBSIDIAN_BRICKS_STAIRS, CreativeModeTab.TAB_BUILDING_BLOCKS);
	public static final RegistryObject<Item> SANDSTONE_BRICKS = block(BloodEyeModBlocks.SANDSTONE_BRICKS, CreativeModeTab.TAB_BUILDING_BLOCKS);
	public static final RegistryObject<Item> SANDSTONE_BRICKS_SLAB = block(BloodEyeModBlocks.SANDSTONE_BRICKS_SLAB, CreativeModeTab.TAB_BUILDING_BLOCKS);
	public static final RegistryObject<Item> SANDSTONE_BRICKS_STAIRS = block(BloodEyeModBlocks.SANDSTONE_BRICKS_STAIRS, CreativeModeTab.TAB_BUILDING_BLOCKS);
	public static final RegistryObject<Item> MOSSY_BRICKS_WALL = block(BloodEyeModBlocks.MOSSY_BRICKS_WALL, CreativeModeTab.TAB_DECORATIONS);
	public static final RegistryObject<Item> OBSIDIAN_BRICKS_WALL = block(BloodEyeModBlocks.OBSIDIAN_BRICKS_WALL, CreativeModeTab.TAB_DECORATIONS);
	public static final RegistryObject<Item> SANDSTONE_BRICKS_WALL = block(BloodEyeModBlocks.SANDSTONE_BRICKS_WALL, CreativeModeTab.TAB_DECORATIONS);
	public static final RegistryObject<Item> POISON_IVY = block(BloodEyeModBlocks.POISON_IVY, CreativeModeTab.TAB_DECORATIONS);
	public static final RegistryObject<Item> NETHER_BUSH = block(BloodEyeModBlocks.NETHER_BUSH, CreativeModeTab.TAB_DECORATIONS);
	public static final RegistryObject<Item> SANDSTONE_PRESSURE_PLATE = block(BloodEyeModBlocks.SANDSTONE_PRESSURE_PLATE, CreativeModeTab.TAB_REDSTONE);
	public static final RegistryObject<Item> SCRAMBLED_EGG = REGISTRY.register("scrambled_egg", () -> new ScrambledeggItem());
	public static final RegistryObject<Item> STONE_DOOR = doubleBlock(BloodEyeModBlocks.STONE_DOOR, CreativeModeTab.TAB_REDSTONE);
	public static final RegistryObject<Item> GOLD_DOOR = doubleBlock(BloodEyeModBlocks.GOLD_DOOR, CreativeModeTab.TAB_REDSTONE);
	public static final RegistryObject<Item> GOLD_BARS = block(BloodEyeModBlocks.GOLD_BARS, CreativeModeTab.TAB_DECORATIONS);
	public static final RegistryObject<Item> C4 = block(BloodEyeModBlocks.C4, CreativeModeTab.TAB_REDSTONE);
	public static final RegistryObject<Item> DRIPSTONE_BLOCK_WET = block(BloodEyeModBlocks.DRIPSTONE_BLOCK_WET, CreativeModeTab.TAB_BUILDING_BLOCKS);
	public static final RegistryObject<Item> GOLD_TRAPDOOR = block(BloodEyeModBlocks.GOLD_TRAPDOOR, CreativeModeTab.TAB_REDSTONE);
	public static final RegistryObject<Item> PLATE = REGISTRY.register("plate", () -> new QuartzplateItem());
	public static final RegistryObject<Item> DISH_CHICKEN_IN_FISH_SAUCE = REGISTRY.register("dish_chicken_in_fish_sauce", () -> new ChickenfishsauceItem());
	public static final RegistryObject<Item> OAK_TABLE = block(BloodEyeModBlocks.OAK_TABLE, CreativeModeTab.TAB_DECORATIONS);
	public static final RegistryObject<Item> OAK_CHAIR = block(BloodEyeModBlocks.OAK_CHAIR, CreativeModeTab.TAB_DECORATIONS);
	public static final RegistryObject<Item> COPPER_NUGGET = REGISTRY.register("copper_nugget", () -> new CopperNuggetItem());

	private static RegistryObject<Item> block(RegistryObject<Block> block, CreativeModeTab tab) {
		return REGISTRY.register(block.getId().getPath(), () -> new BlockItem(block.get(), new Item.Properties().tab(tab)));
	}

	private static RegistryObject<Item> doubleBlock(RegistryObject<Block> block, CreativeModeTab tab) {
		return REGISTRY.register(block.getId().getPath(), () -> new DoubleHighBlockItem(block.get(), new Item.Properties().tab(tab)));
	}
}
