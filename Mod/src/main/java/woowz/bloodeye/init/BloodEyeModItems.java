
/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package woowz.bloodeye.init;

import woowz.bloodeye.item.TransistorItem;
import woowz.bloodeye.item.Sword4Item;
import woowz.bloodeye.item.Sword3redItem;
import woowz.bloodeye.item.Sword3cyanItem;
import woowz.bloodeye.item.Sword3YellowItem;
import woowz.bloodeye.item.Sword3PurpleItem;
import woowz.bloodeye.item.Sword3Item;
import woowz.bloodeye.item.Sword3GreenItem;
import woowz.bloodeye.item.Sword2Item;
import woowz.bloodeye.item.Sword1Item;
import woowz.bloodeye.item.StoneRockItem;
import woowz.bloodeye.item.ScrambledeggsinpotatoItem;
import woowz.bloodeye.item.ScrambledeggItem;
import woowz.bloodeye.item.QuartzplateItem;
import woowz.bloodeye.item.PirateBombItem;
import woowz.bloodeye.item.FlourItem;
import woowz.bloodeye.item.DynamitebombItem;
import woowz.bloodeye.item.CopperSwordItem;
import woowz.bloodeye.item.CopperShovelItem;
import woowz.bloodeye.item.CopperPickaxeItem;
import woowz.bloodeye.item.CopperNuggetItem;
import woowz.bloodeye.item.CopperHoeItem;
import woowz.bloodeye.item.CopperAxeItem;
import woowz.bloodeye.item.ClayBricksItem;
import woowz.bloodeye.item.ChocolateItem;
import woowz.bloodeye.item.ChocolateCandyItem;
import woowz.bloodeye.item.ChickenfishsauceItem;
import woowz.bloodeye.item.CheeseItem;
import woowz.bloodeye.item.CaramelItem;
import woowz.bloodeye.item.CaramelGoldAppleItem;
import woowz.bloodeye.item.CaramelEnchantedGoldenAppleItem;
import woowz.bloodeye.item.CaramelAplleItem;
import woowz.bloodeye.item.CandyItem;
import woowz.bloodeye.item.BananaItem;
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
	public static final RegistryObject<Item> IRON_BRICKS = block(BloodEyeModBlocks.IRON_BRICKS, CreativeModeTab.TAB_BUILDING_BLOCKS);
	public static final RegistryObject<Item> IRON_BRICKS_SLAB = block(BloodEyeModBlocks.IRON_BRICKS_SLAB, CreativeModeTab.TAB_BUILDING_BLOCKS);
	public static final RegistryObject<Item> IRON_BRICKS_STAIRS = block(BloodEyeModBlocks.IRON_BRICKS_STAIRS, CreativeModeTab.TAB_BUILDING_BLOCKS);
	public static final RegistryObject<Item> GOLD_BRICKS = block(BloodEyeModBlocks.GOLD_BRICKS, CreativeModeTab.TAB_BUILDING_BLOCKS);
	public static final RegistryObject<Item> GOLD_BRICKS_SLAB = block(BloodEyeModBlocks.GOLD_BRICKS_SLAB, CreativeModeTab.TAB_BUILDING_BLOCKS);
	public static final RegistryObject<Item> GOLD_BRICKS_STAIRS = block(BloodEyeModBlocks.GOLD_BRICKS_STAIRS, CreativeModeTab.TAB_BUILDING_BLOCKS);
	public static final RegistryObject<Item> EMERALD_BRICKS = block(BloodEyeModBlocks.EMERALD_BRICKS, CreativeModeTab.TAB_BUILDING_BLOCKS);
	public static final RegistryObject<Item> EMERALD_BRICKS_SLAB = block(BloodEyeModBlocks.EMERALD_BRICKS_SLAB, CreativeModeTab.TAB_BUILDING_BLOCKS);
	public static final RegistryObject<Item> EMERALD_BRICKS_STAIRS = block(BloodEyeModBlocks.EMERALD_BRICKS_STAIRS, CreativeModeTab.TAB_BUILDING_BLOCKS);
	public static final RegistryObject<Item> DIAMOND_BRICKS = block(BloodEyeModBlocks.DIAMOND_BRICKS, CreativeModeTab.TAB_BUILDING_BLOCKS);
	public static final RegistryObject<Item> DIAMOND_BRICKS_SLAB = block(BloodEyeModBlocks.DIAMOND_BRICKS_SLAB, CreativeModeTab.TAB_BUILDING_BLOCKS);
	public static final RegistryObject<Item> DIAMOND_BRICKS_STAIRS = block(BloodEyeModBlocks.DIAMOND_BRICKS_STAIRS, CreativeModeTab.TAB_BUILDING_BLOCKS);
	public static final RegistryObject<Item> REDSTONE_BRICKS = block(BloodEyeModBlocks.REDSTONE_BRICKS, CreativeModeTab.TAB_BUILDING_BLOCKS);
	public static final RegistryObject<Item> REDSTONE_BRICKS_SLAB = block(BloodEyeModBlocks.REDSTONE_BRICKS_SLAB, CreativeModeTab.TAB_BUILDING_BLOCKS);
	public static final RegistryObject<Item> REDSTONE_BRICKS_STAIRS = block(BloodEyeModBlocks.REDSTONE_BRICKS_STAIRS, CreativeModeTab.TAB_BUILDING_BLOCKS);
	public static final RegistryObject<Item> NETHERITE_BRICKS = block(BloodEyeModBlocks.NETHERITE_BRICKS, CreativeModeTab.TAB_BUILDING_BLOCKS);
	public static final RegistryObject<Item> NETHERITE_BRICKS_SLAB = block(BloodEyeModBlocks.NETHERITE_BRICKS_SLAB, CreativeModeTab.TAB_BUILDING_BLOCKS);
	public static final RegistryObject<Item> NETHERITE_BRICKS_STAIRS = block(BloodEyeModBlocks.NETHERITE_BRICKS_STAIRS, CreativeModeTab.TAB_BUILDING_BLOCKS);
	public static final RegistryObject<Item> LAPIS_BRICKS = block(BloodEyeModBlocks.LAPIS_BRICKS, CreativeModeTab.TAB_BUILDING_BLOCKS);
	public static final RegistryObject<Item> LAPIS_BRICKS_SLAB = block(BloodEyeModBlocks.LAPIS_BRICKS_SLAB, CreativeModeTab.TAB_BUILDING_BLOCKS);
	public static final RegistryObject<Item> LAPIS_BRICKS_STAIRS = block(BloodEyeModBlocks.LAPIS_BRICKS_STAIRS, CreativeModeTab.TAB_BUILDING_BLOCKS);
	public static final RegistryObject<Item> DRIPSTONE_BLOCK_WET = block(BloodEyeModBlocks.DRIPSTONE_BLOCK_WET, CreativeModeTab.TAB_BUILDING_BLOCKS);
	public static final RegistryObject<Item> DIRT_BONES = block(BloodEyeModBlocks.DIRT_BONES, CreativeModeTab.TAB_BUILDING_BLOCKS);
	public static final RegistryObject<Item> MOSSY_BRICKS = block(BloodEyeModBlocks.MOSSY_BRICKS, CreativeModeTab.TAB_BUILDING_BLOCKS);
	public static final RegistryObject<Item> MOSSY_BRICKS_SLAB = block(BloodEyeModBlocks.MOSSY_BRICKS_SLAB, CreativeModeTab.TAB_BUILDING_BLOCKS);
	public static final RegistryObject<Item> MOSSY_BRICKS_STAIRS = block(BloodEyeModBlocks.MOSSY_BRICKS_STAIRS, CreativeModeTab.TAB_BUILDING_BLOCKS);
	public static final RegistryObject<Item> CLAY_BRICKS = block(BloodEyeModBlocks.CLAY_BRICKS, CreativeModeTab.TAB_BUILDING_BLOCKS);
	public static final RegistryObject<Item> CLAY_BRICKS_SLAB = block(BloodEyeModBlocks.CLAY_BRICKS_SLAB, CreativeModeTab.TAB_BUILDING_BLOCKS);
	public static final RegistryObject<Item> CLAY_BRICKS_STAIRS = block(BloodEyeModBlocks.CLAY_BRICKS_STAIRS, CreativeModeTab.TAB_BUILDING_BLOCKS);
	public static final RegistryObject<Item> OBSIDIAN_BRICKS = block(BloodEyeModBlocks.OBSIDIAN_BRICKS, CreativeModeTab.TAB_BUILDING_BLOCKS);
	public static final RegistryObject<Item> OBSIDIAN_BRICKS_SLAB = block(BloodEyeModBlocks.OBSIDIAN_BRICKS_SLAB, CreativeModeTab.TAB_BUILDING_BLOCKS);
	public static final RegistryObject<Item> OBSIDIAN_BRICKS_STAIRS = block(BloodEyeModBlocks.OBSIDIAN_BRICKS_STAIRS, CreativeModeTab.TAB_BUILDING_BLOCKS);
	public static final RegistryObject<Item> SANDSTONE_BRICKS = block(BloodEyeModBlocks.SANDSTONE_BRICKS, CreativeModeTab.TAB_BUILDING_BLOCKS);
	public static final RegistryObject<Item> SANDSTONE_BRICKS_SLAB = block(BloodEyeModBlocks.SANDSTONE_BRICKS_SLAB, CreativeModeTab.TAB_BUILDING_BLOCKS);
	public static final RegistryObject<Item> SANDSTONE_BRICKS_STAIRS = block(BloodEyeModBlocks.SANDSTONE_BRICKS_STAIRS, CreativeModeTab.TAB_BUILDING_BLOCKS);
	public static final RegistryObject<Item> CLAY_BRICKS_WALL = block(BloodEyeModBlocks.CLAY_BRICKS_WALL, CreativeModeTab.TAB_DECORATIONS);
	public static final RegistryObject<Item> POISON_IVY = block(BloodEyeModBlocks.POISON_IVY, CreativeModeTab.TAB_DECORATIONS);
	public static final RegistryObject<Item> NETHER_BUSH = block(BloodEyeModBlocks.NETHER_BUSH, CreativeModeTab.TAB_DECORATIONS);
	public static final RegistryObject<Item> OAK_TABLE = block(BloodEyeModBlocks.OAK_TABLE, CreativeModeTab.TAB_DECORATIONS);
	public static final RegistryObject<Item> OAK_CHAIR = block(BloodEyeModBlocks.OAK_CHAIR, CreativeModeTab.TAB_DECORATIONS);
	public static final RegistryObject<Item> SPRUCE_TABLE = block(BloodEyeModBlocks.SPRUCE_TABLE, CreativeModeTab.TAB_DECORATIONS);
	public static final RegistryObject<Item> SPRUCE_CHAIR = block(BloodEyeModBlocks.SPRUCE_CHAIR, CreativeModeTab.TAB_DECORATIONS);
	public static final RegistryObject<Item> BIRCH_TABLE = block(BloodEyeModBlocks.BIRCH_TABLE, CreativeModeTab.TAB_DECORATIONS);
	public static final RegistryObject<Item> BIRCH_CHAIR = block(BloodEyeModBlocks.BIRCH_CHAIR, CreativeModeTab.TAB_DECORATIONS);
	public static final RegistryObject<Item> JUNGLE_TABLE = block(BloodEyeModBlocks.JUNGLE_TABLE, CreativeModeTab.TAB_DECORATIONS);
	public static final RegistryObject<Item> JUNGLE_CHAIR = block(BloodEyeModBlocks.JUNGLE_CHAIR, CreativeModeTab.TAB_DECORATIONS);
	public static final RegistryObject<Item> ACACIA_TABLE = block(BloodEyeModBlocks.ACACIA_TABLE, CreativeModeTab.TAB_DECORATIONS);
	public static final RegistryObject<Item> ACACIA_CHAIR = block(BloodEyeModBlocks.ACACIA_CHAIR, CreativeModeTab.TAB_DECORATIONS);
	public static final RegistryObject<Item> DARK_OAK_TABLE = block(BloodEyeModBlocks.DARK_OAK_TABLE, CreativeModeTab.TAB_DECORATIONS);
	public static final RegistryObject<Item> DARK_OAK_CHAIR = block(BloodEyeModBlocks.DARK_OAK_CHAIR, CreativeModeTab.TAB_DECORATIONS);
	public static final RegistryObject<Item> CRIMSON_TABLE = block(BloodEyeModBlocks.CRIMSON_TABLE, CreativeModeTab.TAB_DECORATIONS);
	public static final RegistryObject<Item> CRIMSON_CHAIR = block(BloodEyeModBlocks.CRIMSON_CHAIR, CreativeModeTab.TAB_DECORATIONS);
	public static final RegistryObject<Item> WARPED_TABLE = block(BloodEyeModBlocks.WARPED_TABLE, CreativeModeTab.TAB_DECORATIONS);
	public static final RegistryObject<Item> WARPED_CHAIR = block(BloodEyeModBlocks.WARPED_CHAIR, CreativeModeTab.TAB_DECORATIONS);
	public static final RegistryObject<Item> MANGROVE_TABLE = block(BloodEyeModBlocks.MANGROVE_TABLE, CreativeModeTab.TAB_DECORATIONS);
	public static final RegistryObject<Item> MANGROVE_CHAIR = block(BloodEyeModBlocks.MANGROVE_CHAIR, CreativeModeTab.TAB_DECORATIONS);
	public static final RegistryObject<Item> GOLD_BARS = block(BloodEyeModBlocks.GOLD_BARS, CreativeModeTab.TAB_DECORATIONS);
	public static final RegistryObject<Item> MOSSY_BRICKS_WALL = block(BloodEyeModBlocks.MOSSY_BRICKS_WALL, CreativeModeTab.TAB_DECORATIONS);
	public static final RegistryObject<Item> OBSIDIAN_BRICKS_WALL = block(BloodEyeModBlocks.OBSIDIAN_BRICKS_WALL, CreativeModeTab.TAB_DECORATIONS);
	public static final RegistryObject<Item> SANDSTONE_BRICKS_WALL = block(BloodEyeModBlocks.SANDSTONE_BRICKS_WALL, CreativeModeTab.TAB_DECORATIONS);
	public static final RegistryObject<Item> C4 = block(BloodEyeModBlocks.C4, CreativeModeTab.TAB_REDSTONE);
	public static final RegistryObject<Item> STONE_DOOR = doubleBlock(BloodEyeModBlocks.STONE_DOOR, CreativeModeTab.TAB_REDSTONE);
	public static final RegistryObject<Item> GOLD_DOOR = doubleBlock(BloodEyeModBlocks.GOLD_DOOR, CreativeModeTab.TAB_REDSTONE);
	public static final RegistryObject<Item> GOLD_TRAPDOOR = block(BloodEyeModBlocks.GOLD_TRAPDOOR, CreativeModeTab.TAB_REDSTONE);
	public static final RegistryObject<Item> SANDSTONE_PRESSURE_PLATE = block(BloodEyeModBlocks.SANDSTONE_PRESSURE_PLATE, CreativeModeTab.TAB_REDSTONE);
	public static final RegistryObject<Item> SCRAMBLED_EGG = REGISTRY.register("scrambled_egg", () -> new ScrambledeggItem());
	public static final RegistryObject<Item> CHOCOLATE = REGISTRY.register("chocolate", () -> new ChocolateItem());
	public static final RegistryObject<Item> CARAMEL = REGISTRY.register("caramel", () -> new CaramelItem());
	public static final RegistryObject<Item> CARAMEL_APPLE = REGISTRY.register("caramel_apple", () -> new CaramelAplleItem());
	public static final RegistryObject<Item> CARAMEL_GOLDEN_APPLE = REGISTRY.register("caramel_golden_apple", () -> new CaramelGoldAppleItem());
	public static final RegistryObject<Item> CARAMEL_ENCHANTED_GOLDEN_APPLE = REGISTRY.register("caramel_enchanted_golden_apple", () -> new CaramelEnchantedGoldenAppleItem());
	public static final RegistryObject<Item> DISH_CHICKEN_IN_FISH_SAUCE = REGISTRY.register("dish_chicken_in_fish_sauce", () -> new ChickenfishsauceItem());
	public static final RegistryObject<Item> BAKED_POTATO_SCRAMBLED_EGG = REGISTRY.register("baked_potato_scrambled_egg", () -> new ScrambledeggsinpotatoItem());
	public static final RegistryObject<Item> CHEESE = REGISTRY.register("cheese", () -> new CheeseItem());
	public static final RegistryObject<Item> BANANA = REGISTRY.register("banana", () -> new BananaItem());
	public static final RegistryObject<Item> ROCK = REGISTRY.register("rock", () -> new StoneRockItem());
	public static final RegistryObject<Item> COPPER_NUGGET = REGISTRY.register("copper_nugget", () -> new CopperNuggetItem());
	public static final RegistryObject<Item> PLATE = REGISTRY.register("plate", () -> new QuartzplateItem());
	public static final RegistryObject<Item> FLOUR = REGISTRY.register("flour", () -> new FlourItem());
	public static final RegistryObject<Item> CLAY_BRICK = REGISTRY.register("clay_brick", () -> new ClayBricksItem());
	public static final RegistryObject<Item> COPPER_SWORD = REGISTRY.register("copper_sword", () -> new CopperSwordItem());
	public static final RegistryObject<Item> DYNAMITE_BOMB = REGISTRY.register("dynamite_bomb", () -> new DynamitebombItem());
	public static final RegistryObject<Item> CANNONBALL_BOMB = REGISTRY.register("cannonball_bomb", () -> new PirateBombItem());
	public static final RegistryObject<Item> COPPER_AXE = REGISTRY.register("copper_axe", () -> new CopperAxeItem());
	public static final RegistryObject<Item> COPPER_PICKAXE = REGISTRY.register("copper_pickaxe", () -> new CopperPickaxeItem());
	public static final RegistryObject<Item> COPPER_SHOVEL = REGISTRY.register("copper_shovel", () -> new CopperShovelItem());
	public static final RegistryObject<Item> COPPER_HOE = REGISTRY.register("copper_hoe", () -> new CopperHoeItem());
	public static final RegistryObject<Item> LEANING_STICK = block(BloodEyeModBlocks.LEANING_STICK, null);
	public static final RegistryObject<Item> LEANING_ROCK = block(BloodEyeModBlocks.LEANING_ROCK, null);
	public static final RegistryObject<Item> WEATHER_DETECTOR = block(BloodEyeModBlocks.WEATHER_DETECTOR, CreativeModeTab.TAB_REDSTONE);
	public static final RegistryObject<Item> TRANSISTOR = REGISTRY.register("transistor", () -> new TransistorItem());
	public static final RegistryObject<Item> CHEESE_BLOCK = block(BloodEyeModBlocks.CHEESE_BLOCK, CreativeModeTab.TAB_FOOD);
	public static final RegistryObject<Item> CAULDRON_MILK = block(BloodEyeModBlocks.CAULDRON_MILK, null);
	public static final RegistryObject<Item> CAULDRON_CHEESE = block(BloodEyeModBlocks.CAULDRON_CHEESE, null);
	public static final RegistryObject<Item> SWORD_TEMP = REGISTRY.register("sword_temp", () -> new Sword1Item());
	public static final RegistryObject<Item> SWORD_MAELSTROM = REGISTRY.register("sword_maelstrom", () -> new Sword2Item());
	public static final RegistryObject<Item> SWORD_KARDAZONE = REGISTRY.register("sword_kardazone", () -> new Sword3Item());
	public static final RegistryObject<Item> SWORD_KARDAZONE_RED = REGISTRY.register("sword_kardazone_red", () -> new Sword3redItem());
	public static final RegistryObject<Item> SWORD_KARDAZONE_BLUE = REGISTRY.register("sword_kardazone_blue", () -> new Sword3cyanItem());
	public static final RegistryObject<Item> SWORD_KARDAZONE_GREEN = REGISTRY.register("sword_kardazone_green", () -> new Sword3GreenItem());
	public static final RegistryObject<Item> SWORD_KARDAZONE_YELLOW = REGISTRY.register("sword_kardazone_yellow", () -> new Sword3YellowItem());
	public static final RegistryObject<Item> SWORD_KARDAZONE_MAGENTA = REGISTRY.register("sword_kardazone_magenta", () -> new Sword3PurpleItem());
	public static final RegistryObject<Item> CHOCOLATE_CANDY = REGISTRY.register("chocolate_candy", () -> new ChocolateCandyItem());
	public static final RegistryObject<Item> CANDY = REGISTRY.register("candy", () -> new CandyItem());
	public static final RegistryObject<Item> SWORD_VAMPIRE = REGISTRY.register("sword_vampire", () -> new Sword4Item());
	public static final RegistryObject<Item> COBBLESTONE_DIRTY = block(BloodEyeModBlocks.COBBLESTONE_DIRTY, CreativeModeTab.TAB_BUILDING_BLOCKS);

	private static RegistryObject<Item> block(RegistryObject<Block> block, CreativeModeTab tab) {
		return REGISTRY.register(block.getId().getPath(), () -> new BlockItem(block.get(), new Item.Properties().tab(tab)));
	}

	private static RegistryObject<Item> doubleBlock(RegistryObject<Block> block, CreativeModeTab tab) {
		return REGISTRY.register(block.getId().getPath(), () -> new DoubleHighBlockItem(block.get(), new Item.Properties().tab(tab)));
	}
}
