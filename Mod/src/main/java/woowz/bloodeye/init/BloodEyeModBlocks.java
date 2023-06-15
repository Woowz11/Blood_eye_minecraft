
/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package woowz.bloodeye.init;

import woowz.bloodeye.block.WeatherDetectorBlock;
import woowz.bloodeye.block.WarpedTableBlock;
import woowz.bloodeye.block.WarpedChairBlock;
import woowz.bloodeye.block.StonedoorBlock;
import woowz.bloodeye.block.SpruceTableBlock;
import woowz.bloodeye.block.SpruceChairBlock;
import woowz.bloodeye.block.SandstonebrickswallBlock;
import woowz.bloodeye.block.SandstonebricksstairsBlock;
import woowz.bloodeye.block.SandstonePressPlateBlock;
import woowz.bloodeye.block.SandstoneBricksslabBlock;
import woowz.bloodeye.block.SandstoneBricksBlock;
import woowz.bloodeye.block.RedstoneBricksWallBlock;
import woowz.bloodeye.block.RedstoneBricksStairsBlock;
import woowz.bloodeye.block.RedstoneBricksSlabBlock;
import woowz.bloodeye.block.RedstoneBricksBlock;
import woowz.bloodeye.block.PoisonIvyBlock;
import woowz.bloodeye.block.ObsidianbrickswallBlock;
import woowz.bloodeye.block.ObsidianbricksstairsBlock;
import woowz.bloodeye.block.ObsidianbricksslabBlock;
import woowz.bloodeye.block.ObsidianbricksBlock;
import woowz.bloodeye.block.OaktableBlock;
import woowz.bloodeye.block.OakChairBlock;
import woowz.bloodeye.block.NoteDataBlockPlusBlock;
import woowz.bloodeye.block.NoteDataBlockBlock;
import woowz.bloodeye.block.NetherriteBricksBlock;
import woowz.bloodeye.block.NetheriteBricksWallBlock;
import woowz.bloodeye.block.NetheriteBricksStairsBlock;
import woowz.bloodeye.block.NetheriteBricksSlabBlock;
import woowz.bloodeye.block.NetherbushBlock;
import woowz.bloodeye.block.MossybricksBlock;
import woowz.bloodeye.block.MossyBricksWallBlock;
import woowz.bloodeye.block.MossyBricksStepsBlock;
import woowz.bloodeye.block.MossyBricksSlabBlock;
import woowz.bloodeye.block.MangroveTableBlock;
import woowz.bloodeye.block.MangroveChairBlock;
import woowz.bloodeye.block.LaystickBlock;
import woowz.bloodeye.block.LayRockBlock;
import woowz.bloodeye.block.LapisBricksWallBlock;
import woowz.bloodeye.block.LapisBricksStairsBlock;
import woowz.bloodeye.block.LapisBricksSlabBlock;
import woowz.bloodeye.block.LapisBricksBlock;
import woowz.bloodeye.block.JungleTableBlock;
import woowz.bloodeye.block.JungleChairBlock;
import woowz.bloodeye.block.IronBricksWallBlock;
import woowz.bloodeye.block.IronBricksStairsBlock;
import woowz.bloodeye.block.IronBricksSlabBlock;
import woowz.bloodeye.block.IronBricksBlock;
import woowz.bloodeye.block.GoldbarsBlock;
import woowz.bloodeye.block.GoldTrapdoorBlock;
import woowz.bloodeye.block.GoldDoorBlock;
import woowz.bloodeye.block.GoldBricksWallBlock;
import woowz.bloodeye.block.GoldBricksStairsBlock;
import woowz.bloodeye.block.GoldBricksSlabBlock;
import woowz.bloodeye.block.GoldBricksBlock;
import woowz.bloodeye.block.EmeraldsBricksStairsBlock;
import woowz.bloodeye.block.EmeraldsBricksSlabBlock;
import woowz.bloodeye.block.EmeraldsBricksBlock;
import woowz.bloodeye.block.EmeraldBricksWallBlock;
import woowz.bloodeye.block.DripstonewetBlock;
import woowz.bloodeye.block.DirtRockBlock;
import woowz.bloodeye.block.DirtBonesBlock;
import woowz.bloodeye.block.DiamondsBricksStairsBlock;
import woowz.bloodeye.block.DiamondsBricksSlabBlock;
import woowz.bloodeye.block.DiamondBricksWallBlock;
import woowz.bloodeye.block.DiamodsBricksBlock;
import woowz.bloodeye.block.DarkOakTableBlock;
import woowz.bloodeye.block.DarkOakChairBlock;
import woowz.bloodeye.block.CrimsonTableBlock;
import woowz.bloodeye.block.CrimsonChairBlock;
import woowz.bloodeye.block.CobblestoneDirtyWallBlock;
import woowz.bloodeye.block.CobblestoneDirtyStairsBlock;
import woowz.bloodeye.block.CobblestoneDirtySlabBlock;
import woowz.bloodeye.block.CobblestoneDirtyBlock;
import woowz.bloodeye.block.ClayBricksWallBlock;
import woowz.bloodeye.block.ClayBricksStairsBlock;
import woowz.bloodeye.block.ClayBricksSlabBlock;
import woowz.bloodeye.block.ClayBricksBlockBlock;
import woowz.bloodeye.block.ChocolateBlockBlock;
import woowz.bloodeye.block.CheeseBlockBlock;
import woowz.bloodeye.block.CauldronMilkBlock;
import woowz.bloodeye.block.CauldronCheeseBlock;
import woowz.bloodeye.block.C4Block;
import woowz.bloodeye.block.BirchTableBlock;
import woowz.bloodeye.block.BirchChairBlock;
import woowz.bloodeye.block.BigPotBlock;
import woowz.bloodeye.block.AcaciaTableBlock;
import woowz.bloodeye.block.AcaciaChairBlock;
import woowz.bloodeye.BloodEyeMod;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.client.event.RegisterColorHandlersEvent;
import net.minecraftforge.api.distmarker.Dist;

import net.minecraft.world.level.block.Block;

public class BloodEyeModBlocks {
	public static final DeferredRegister<Block> REGISTRY = DeferredRegister.create(ForgeRegistries.BLOCKS, BloodEyeMod.MODID);
	public static final RegistryObject<Block> IRON_BRICKS = REGISTRY.register("iron_bricks", () -> new IronBricksBlock());
	public static final RegistryObject<Block> IRON_BRICKS_SLAB = REGISTRY.register("iron_bricks_slab", () -> new IronBricksSlabBlock());
	public static final RegistryObject<Block> IRON_BRICKS_STAIRS = REGISTRY.register("iron_bricks_stairs", () -> new IronBricksStairsBlock());
	public static final RegistryObject<Block> GOLD_BRICKS = REGISTRY.register("gold_bricks", () -> new GoldBricksBlock());
	public static final RegistryObject<Block> GOLD_BRICKS_SLAB = REGISTRY.register("gold_bricks_slab", () -> new GoldBricksSlabBlock());
	public static final RegistryObject<Block> GOLD_BRICKS_STAIRS = REGISTRY.register("gold_bricks_stairs", () -> new GoldBricksStairsBlock());
	public static final RegistryObject<Block> EMERALD_BRICKS = REGISTRY.register("emerald_bricks", () -> new EmeraldsBricksBlock());
	public static final RegistryObject<Block> EMERALD_BRICKS_SLAB = REGISTRY.register("emerald_bricks_slab", () -> new EmeraldsBricksSlabBlock());
	public static final RegistryObject<Block> EMERALD_BRICKS_STAIRS = REGISTRY.register("emerald_bricks_stairs", () -> new EmeraldsBricksStairsBlock());
	public static final RegistryObject<Block> DIAMOND_BRICKS = REGISTRY.register("diamond_bricks", () -> new DiamodsBricksBlock());
	public static final RegistryObject<Block> DIAMOND_BRICKS_SLAB = REGISTRY.register("diamond_bricks_slab", () -> new DiamondsBricksSlabBlock());
	public static final RegistryObject<Block> DIAMOND_BRICKS_STAIRS = REGISTRY.register("diamond_bricks_stairs", () -> new DiamondsBricksStairsBlock());
	public static final RegistryObject<Block> REDSTONE_BRICKS = REGISTRY.register("redstone_bricks", () -> new RedstoneBricksBlock());
	public static final RegistryObject<Block> REDSTONE_BRICKS_SLAB = REGISTRY.register("redstone_bricks_slab", () -> new RedstoneBricksSlabBlock());
	public static final RegistryObject<Block> REDSTONE_BRICKS_STAIRS = REGISTRY.register("redstone_bricks_stairs", () -> new RedstoneBricksStairsBlock());
	public static final RegistryObject<Block> NETHERITE_BRICKS = REGISTRY.register("netherite_bricks", () -> new NetherriteBricksBlock());
	public static final RegistryObject<Block> NETHERITE_BRICKS_SLAB = REGISTRY.register("netherite_bricks_slab", () -> new NetheriteBricksSlabBlock());
	public static final RegistryObject<Block> NETHERITE_BRICKS_STAIRS = REGISTRY.register("netherite_bricks_stairs", () -> new NetheriteBricksStairsBlock());
	public static final RegistryObject<Block> LAPIS_BRICKS = REGISTRY.register("lapis_bricks", () -> new LapisBricksBlock());
	public static final RegistryObject<Block> LAPIS_BRICKS_SLAB = REGISTRY.register("lapis_bricks_slab", () -> new LapisBricksSlabBlock());
	public static final RegistryObject<Block> LAPIS_BRICKS_STAIRS = REGISTRY.register("lapis_bricks_stairs", () -> new LapisBricksStairsBlock());
	public static final RegistryObject<Block> DRIPSTONE_BLOCK_WET = REGISTRY.register("dripstone_block_wet", () -> new DripstonewetBlock());
	public static final RegistryObject<Block> DIRT_BONES = REGISTRY.register("dirt_bones", () -> new DirtBonesBlock());
	public static final RegistryObject<Block> DIRT_ROCK = REGISTRY.register("dirt_rock", () -> new DirtRockBlock());
	public static final RegistryObject<Block> COBBLESTONE_DIRTY = REGISTRY.register("cobblestone_dirty", () -> new CobblestoneDirtyBlock());
	public static final RegistryObject<Block> COBBLESTONE_DIRTY_SLAB = REGISTRY.register("cobblestone_dirty_slab", () -> new CobblestoneDirtySlabBlock());
	public static final RegistryObject<Block> COBBLESTONE_DIRTY_STAIRS = REGISTRY.register("cobblestone_dirty_stairs", () -> new CobblestoneDirtyStairsBlock());
	public static final RegistryObject<Block> MOSSY_BRICKS = REGISTRY.register("mossy_bricks", () -> new MossybricksBlock());
	public static final RegistryObject<Block> MOSSY_BRICKS_SLAB = REGISTRY.register("mossy_bricks_slab", () -> new MossyBricksSlabBlock());
	public static final RegistryObject<Block> MOSSY_BRICKS_STAIRS = REGISTRY.register("mossy_bricks_stairs", () -> new MossyBricksStepsBlock());
	public static final RegistryObject<Block> CLAY_BRICKS = REGISTRY.register("clay_bricks", () -> new ClayBricksBlockBlock());
	public static final RegistryObject<Block> CLAY_BRICKS_SLAB = REGISTRY.register("clay_bricks_slab", () -> new ClayBricksSlabBlock());
	public static final RegistryObject<Block> CLAY_BRICKS_STAIRS = REGISTRY.register("clay_bricks_stairs", () -> new ClayBricksStairsBlock());
	public static final RegistryObject<Block> OBSIDIAN_BRICKS = REGISTRY.register("obsidian_bricks", () -> new ObsidianbricksBlock());
	public static final RegistryObject<Block> OBSIDIAN_BRICKS_SLAB = REGISTRY.register("obsidian_bricks_slab", () -> new ObsidianbricksslabBlock());
	public static final RegistryObject<Block> OBSIDIAN_BRICKS_STAIRS = REGISTRY.register("obsidian_bricks_stairs", () -> new ObsidianbricksstairsBlock());
	public static final RegistryObject<Block> SANDSTONE_BRICKS = REGISTRY.register("sandstone_bricks", () -> new SandstoneBricksBlock());
	public static final RegistryObject<Block> SANDSTONE_BRICKS_SLAB = REGISTRY.register("sandstone_bricks_slab", () -> new SandstoneBricksslabBlock());
	public static final RegistryObject<Block> SANDSTONE_BRICKS_STAIRS = REGISTRY.register("sandstone_bricks_stairs", () -> new SandstonebricksstairsBlock());
	public static final RegistryObject<Block> GOLD_BARS = REGISTRY.register("gold_bars", () -> new GoldbarsBlock());
	public static final RegistryObject<Block> IRON_BRICKS_WALL = REGISTRY.register("iron_bricks_wall", () -> new IronBricksWallBlock());
	public static final RegistryObject<Block> GOLD_BRICKS_WALL = REGISTRY.register("gold_bricks_wall", () -> new GoldBricksWallBlock());
	public static final RegistryObject<Block> EMERALD_BRICKS_WALL = REGISTRY.register("emerald_bricks_wall", () -> new EmeraldBricksWallBlock());
	public static final RegistryObject<Block> DIAMOND_BRICKS_WALL = REGISTRY.register("diamond_bricks_wall", () -> new DiamondBricksWallBlock());
	public static final RegistryObject<Block> REDSTONE_BRICKS_WALL = REGISTRY.register("redstone_bricks_wall", () -> new RedstoneBricksWallBlock());
	public static final RegistryObject<Block> NETHERITE_BRICKS_WALL = REGISTRY.register("netherite_bricks_wall", () -> new NetheriteBricksWallBlock());
	public static final RegistryObject<Block> LAPIS_BRICKS_WALL = REGISTRY.register("lapis_bricks_wall", () -> new LapisBricksWallBlock());
	public static final RegistryObject<Block> COBBLESTONE_DIRTY_WALL = REGISTRY.register("cobblestone_dirty_wall", () -> new CobblestoneDirtyWallBlock());
	public static final RegistryObject<Block> MOSSY_BRICKS_WALL = REGISTRY.register("mossy_bricks_wall", () -> new MossyBricksWallBlock());
	public static final RegistryObject<Block> CLAY_BRICKS_WALL = REGISTRY.register("clay_bricks_wall", () -> new ClayBricksWallBlock());
	public static final RegistryObject<Block> OBSIDIAN_BRICKS_WALL = REGISTRY.register("obsidian_bricks_wall", () -> new ObsidianbrickswallBlock());
	public static final RegistryObject<Block> SANDSTONE_BRICKS_WALL = REGISTRY.register("sandstone_bricks_wall", () -> new SandstonebrickswallBlock());
	public static final RegistryObject<Block> POISON_IVY = REGISTRY.register("poison_ivy", () -> new PoisonIvyBlock());
	public static final RegistryObject<Block> NETHER_BUSH = REGISTRY.register("nether_bush", () -> new NetherbushBlock());
	public static final RegistryObject<Block> OAK_TABLE = REGISTRY.register("oak_table", () -> new OaktableBlock());
	public static final RegistryObject<Block> OAK_CHAIR = REGISTRY.register("oak_chair", () -> new OakChairBlock());
	public static final RegistryObject<Block> SPRUCE_TABLE = REGISTRY.register("spruce_table", () -> new SpruceTableBlock());
	public static final RegistryObject<Block> SPRUCE_CHAIR = REGISTRY.register("spruce_chair", () -> new SpruceChairBlock());
	public static final RegistryObject<Block> BIRCH_TABLE = REGISTRY.register("birch_table", () -> new BirchTableBlock());
	public static final RegistryObject<Block> BIRCH_CHAIR = REGISTRY.register("birch_chair", () -> new BirchChairBlock());
	public static final RegistryObject<Block> JUNGLE_TABLE = REGISTRY.register("jungle_table", () -> new JungleTableBlock());
	public static final RegistryObject<Block> JUNGLE_CHAIR = REGISTRY.register("jungle_chair", () -> new JungleChairBlock());
	public static final RegistryObject<Block> ACACIA_TABLE = REGISTRY.register("acacia_table", () -> new AcaciaTableBlock());
	public static final RegistryObject<Block> ACACIA_CHAIR = REGISTRY.register("acacia_chair", () -> new AcaciaChairBlock());
	public static final RegistryObject<Block> DARK_OAK_TABLE = REGISTRY.register("dark_oak_table", () -> new DarkOakTableBlock());
	public static final RegistryObject<Block> DARK_OAK_CHAIR = REGISTRY.register("dark_oak_chair", () -> new DarkOakChairBlock());
	public static final RegistryObject<Block> CRIMSON_TABLE = REGISTRY.register("crimson_table", () -> new CrimsonTableBlock());
	public static final RegistryObject<Block> CRIMSON_CHAIR = REGISTRY.register("crimson_chair", () -> new CrimsonChairBlock());
	public static final RegistryObject<Block> WARPED_TABLE = REGISTRY.register("warped_table", () -> new WarpedTableBlock());
	public static final RegistryObject<Block> WARPED_CHAIR = REGISTRY.register("warped_chair", () -> new WarpedChairBlock());
	public static final RegistryObject<Block> MANGROVE_TABLE = REGISTRY.register("mangrove_table", () -> new MangroveTableBlock());
	public static final RegistryObject<Block> MANGROVE_CHAIR = REGISTRY.register("mangrove_chair", () -> new MangroveChairBlock());
	public static final RegistryObject<Block> ANCIENT_VASE = REGISTRY.register("ancient_vase", () -> new BigPotBlock());
	public static final RegistryObject<Block> WEATHER_DETECTOR = REGISTRY.register("weather_detector", () -> new WeatherDetectorBlock());
	public static final RegistryObject<Block> C4 = REGISTRY.register("c4", () -> new C4Block());
	public static final RegistryObject<Block> STONE_DOOR = REGISTRY.register("stone_door", () -> new StonedoorBlock());
	public static final RegistryObject<Block> GOLD_DOOR = REGISTRY.register("gold_door", () -> new GoldDoorBlock());
	public static final RegistryObject<Block> GOLD_TRAPDOOR = REGISTRY.register("gold_trapdoor", () -> new GoldTrapdoorBlock());
	public static final RegistryObject<Block> SANDSTONE_PRESSURE_PLATE = REGISTRY.register("sandstone_pressure_plate", () -> new SandstonePressPlateBlock());
	public static final RegistryObject<Block> CHOCOLATE_BLOCK = REGISTRY.register("chocolate_block", () -> new ChocolateBlockBlock());
	public static final RegistryObject<Block> CHEESE_BLOCK = REGISTRY.register("cheese_block", () -> new CheeseBlockBlock());
	public static final RegistryObject<Block> LEANING_STICK = REGISTRY.register("leaning_stick", () -> new LaystickBlock());
	public static final RegistryObject<Block> LEANING_ROCK = REGISTRY.register("leaning_rock", () -> new LayRockBlock());
	public static final RegistryObject<Block> CAULDRON_MILK = REGISTRY.register("cauldron_milk", () -> new CauldronMilkBlock());
	public static final RegistryObject<Block> CAULDRON_CHEESE = REGISTRY.register("cauldron_cheese", () -> new CauldronCheeseBlock());
	public static final RegistryObject<Block> NOTE_DATA_BLOCK = REGISTRY.register("note_data_block", () -> new NoteDataBlockBlock());
	public static final RegistryObject<Block> NOTE_DATA_BLOCK_PLUS = REGISTRY.register("note_data_block_plus", () -> new NoteDataBlockPlusBlock());

	@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
	public static class ClientSideHandler {
		@SubscribeEvent
		public static void blockColorLoad(RegisterColorHandlersEvent.Block event) {
			PoisonIvyBlock.blockColorLoad(event);
		}

		@SubscribeEvent
		public static void itemColorLoad(RegisterColorHandlersEvent.Item event) {
			PoisonIvyBlock.itemColorLoad(event);
		}
	}
}
