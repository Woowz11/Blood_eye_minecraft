
/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package woowz.bloodeye.init;

import woowz.bloodeye.block.StonedoorBlock;
import woowz.bloodeye.block.SandstonebrickswallBlock;
import woowz.bloodeye.block.SandstonebricksstairsBlock;
import woowz.bloodeye.block.SandstonePressPlateBlock;
import woowz.bloodeye.block.SandstoneBricksslabBlock;
import woowz.bloodeye.block.SandstoneBricksBlock;
import woowz.bloodeye.block.PoisonIvyBlock;
import woowz.bloodeye.block.ObsidianbrickswallBlock;
import woowz.bloodeye.block.ObsidianbricksstairsBlock;
import woowz.bloodeye.block.ObsidianbricksslabBlock;
import woowz.bloodeye.block.ObsidianbricksBlock;
import woowz.bloodeye.block.OaktableBlock;
import woowz.bloodeye.block.OakChairBlock;
import woowz.bloodeye.block.NetherbushBlock;
import woowz.bloodeye.block.MossybricksBlock;
import woowz.bloodeye.block.MossyBricksWallBlock;
import woowz.bloodeye.block.MossyBricksStepsBlock;
import woowz.bloodeye.block.MossyBricksSlabBlock;
import woowz.bloodeye.block.GoldbarsBlock;
import woowz.bloodeye.block.GoldTrapdoorBlock;
import woowz.bloodeye.block.GoldDoorBlock;
import woowz.bloodeye.block.DripstonewetBlock;
import woowz.bloodeye.block.C4Block;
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
	public static final RegistryObject<Block> MOSSY_BRICKS = REGISTRY.register("mossy_bricks", () -> new MossybricksBlock());
	public static final RegistryObject<Block> MOSSY_BRICKS_SLAB = REGISTRY.register("mossy_bricks_slab", () -> new MossyBricksSlabBlock());
	public static final RegistryObject<Block> MOSSY_BRICKS_STAIRS = REGISTRY.register("mossy_bricks_stairs", () -> new MossyBricksStepsBlock());
	public static final RegistryObject<Block> OBSIDIAN_BRICKS = REGISTRY.register("obsidian_bricks", () -> new ObsidianbricksBlock());
	public static final RegistryObject<Block> OBSIDIAN_BRICKS_SLAB = REGISTRY.register("obsidian_bricks_slab", () -> new ObsidianbricksslabBlock());
	public static final RegistryObject<Block> OBSIDIAN_BRICKS_STAIRS = REGISTRY.register("obsidian_bricks_stairs", () -> new ObsidianbricksstairsBlock());
	public static final RegistryObject<Block> SANDSTONE_BRICKS = REGISTRY.register("sandstone_bricks", () -> new SandstoneBricksBlock());
	public static final RegistryObject<Block> SANDSTONE_BRICKS_SLAB = REGISTRY.register("sandstone_bricks_slab", () -> new SandstoneBricksslabBlock());
	public static final RegistryObject<Block> SANDSTONE_BRICKS_STAIRS = REGISTRY.register("sandstone_bricks_stairs", () -> new SandstonebricksstairsBlock());
	public static final RegistryObject<Block> MOSSY_BRICKS_WALL = REGISTRY.register("mossy_bricks_wall", () -> new MossyBricksWallBlock());
	public static final RegistryObject<Block> OBSIDIAN_BRICKS_WALL = REGISTRY.register("obsidian_bricks_wall", () -> new ObsidianbrickswallBlock());
	public static final RegistryObject<Block> SANDSTONE_BRICKS_WALL = REGISTRY.register("sandstone_bricks_wall", () -> new SandstonebrickswallBlock());
	public static final RegistryObject<Block> POISON_IVY = REGISTRY.register("poison_ivy", () -> new PoisonIvyBlock());
	public static final RegistryObject<Block> NETHER_BUSH = REGISTRY.register("nether_bush", () -> new NetherbushBlock());
	public static final RegistryObject<Block> SANDSTONE_PRESSURE_PLATE = REGISTRY.register("sandstone_pressure_plate", () -> new SandstonePressPlateBlock());
	public static final RegistryObject<Block> STONE_DOOR = REGISTRY.register("stone_door", () -> new StonedoorBlock());
	public static final RegistryObject<Block> GOLD_DOOR = REGISTRY.register("gold_door", () -> new GoldDoorBlock());
	public static final RegistryObject<Block> GOLD_BARS = REGISTRY.register("gold_bars", () -> new GoldbarsBlock());
	public static final RegistryObject<Block> C4 = REGISTRY.register("c4", () -> new C4Block());
	public static final RegistryObject<Block> DRIPSTONE_BLOCK_WET = REGISTRY.register("dripstone_block_wet", () -> new DripstonewetBlock());
	public static final RegistryObject<Block> GOLD_TRAPDOOR = REGISTRY.register("gold_trapdoor", () -> new GoldTrapdoorBlock());
	public static final RegistryObject<Block> OAK_TABLE = REGISTRY.register("oak_table", () -> new OaktableBlock());
	public static final RegistryObject<Block> OAK_CHAIR = REGISTRY.register("oak_chair", () -> new OakChairBlock());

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
