
/*
*	MCreator note: This file will be REGENERATED on each build.
*/
package woowz.bloodeye.init;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.event.village.WandererTradesEvent;
import net.minecraftforge.event.village.VillagerTradesEvent;
import net.minecraftforge.common.BasicItemListing;

import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.npc.VillagerProfession;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.FORGE)
public class BloodEyeModTrades {
	@SubscribeEvent
	public static void registerWanderingTrades(WandererTradesEvent event) {
		event.getGenericTrades().add(new BasicItemListing(new ItemStack(Items.EMERALD, 3),

				new ItemStack(Blocks.WARPED_STEM, 5), 12, 5, 0.05f));
		event.getGenericTrades().add(new BasicItemListing(new ItemStack(Items.EMERALD, 3),

				new ItemStack(Blocks.CRIMSON_STEM, 5), 12, 5, 0.05f));
		event.getGenericTrades().add(new BasicItemListing(new ItemStack(Blocks.EMERALD_BLOCK, 64), new ItemStack(Blocks.EMERALD_BLOCK, 64), new ItemStack(Items.NETHER_STAR), 1, 5, 0.05f));
		event.getGenericTrades().add(new BasicItemListing(new ItemStack(Items.EMERALD, 3),

				new ItemStack(Blocks.SCULK, 5), 12, 5, 0.05f));
		event.getGenericTrades().add(new BasicItemListing(new ItemStack(Items.EMERALD),

				new ItemStack(Blocks.TNT, 16), 4, 5, 0.05f));
		event.getGenericTrades().add(new BasicItemListing(new ItemStack(Items.EMERALD),

				new ItemStack(Blocks.MELON, 4), 4, 5, 0.05f));
		event.getGenericTrades().add(new BasicItemListing(new ItemStack(Items.EMERALD),

				new ItemStack(Items.AMETHYST_SHARD, 6), 6, 5, 0.05f));
		event.getGenericTrades().add(new BasicItemListing(new ItemStack(Items.EMERALD, 27),

				new ItemStack(Items.TRIDENT), 1, 5, 0.05f));
		event.getGenericTrades().add(new BasicItemListing(new ItemStack(Items.EMERALD),

				new ItemStack(Items.CAKE), 3, 5, 0.05f));
		event.getGenericTrades().add(new BasicItemListing(new ItemStack(Items.EMERALD),

				new ItemStack(Blocks.MAGMA_BLOCK, 4), 6, 5, 0.05f));
		event.getGenericTrades().add(new BasicItemListing(new ItemStack(Items.EMERALD),

				new ItemStack(Blocks.SOUL_SAND, 4), 4, 5, 0.05f));
		event.getGenericTrades().add(new BasicItemListing(new ItemStack(Items.EMERALD),

				new ItemStack(Blocks.SHROOMLIGHT, 5), 5, 5, 0.05f));
		event.getGenericTrades().add(new BasicItemListing(new ItemStack(Items.EMERALD, 3),

				new ItemStack(Blocks.DIAMOND_ORE, 3), 2, 5, 0.05f));
		event.getGenericTrades().add(new BasicItemListing(new ItemStack(Items.EMERALD),

				new ItemStack(Blocks.TORCH, 64), 3, 5, 0.05f));
		event.getGenericTrades().add(new BasicItemListing(new ItemStack(Items.EMERALD),

				new ItemStack(Blocks.SPORE_BLOSSOM, 2), 3, 5, 0.05f));
		event.getGenericTrades().add(new BasicItemListing(new ItemStack(Items.EMERALD, 27),

				new ItemStack(Items.HEART_OF_THE_SEA), 2, 5, 0.05f));
		event.getGenericTrades().add(new BasicItemListing(new ItemStack(Items.EMERALD),

				new ItemStack(Blocks.CAMPFIRE, 6), 1, 5, 0.05f));
		event.getGenericTrades().add(new BasicItemListing(new ItemStack(Items.COOKED_CHICKEN, 16),

				new ItemStack(Items.EMERALD, 3), 2, 5, 0.05f));
		event.getGenericTrades().add(new BasicItemListing(new ItemStack(Items.COOKED_COD, 16),

				new ItemStack(Items.EMERALD, 3), 2, 5, 0.05f));
		event.getGenericTrades().add(new BasicItemListing(new ItemStack(Items.COOKED_SALMON, 8),

				new ItemStack(Items.EMERALD, 3), 2, 5, 0.05f));
		event.getGenericTrades().add(new BasicItemListing(new ItemStack(Items.COOKED_PORKCHOP, 16),

				new ItemStack(Items.EMERALD, 3), 2, 5, 0.05f));
		event.getGenericTrades().add(new BasicItemListing(new ItemStack(Items.COOKED_BEEF, 16),

				new ItemStack(Items.EMERALD, 3), 2, 5, 0.05f));
		event.getGenericTrades().add(new BasicItemListing(new ItemStack(Items.COOKED_RABBIT, 8),

				new ItemStack(Items.EMERALD, 3), 2, 5, 0.05f));
		event.getGenericTrades().add(new BasicItemListing(new ItemStack(Items.COOKED_MUTTON, 16),

				new ItemStack(Items.EMERALD, 3), 2, 5, 0.05f));
		event.getGenericTrades().add(new BasicItemListing(new ItemStack(Items.EMERALD, 8),

				new ItemStack(Blocks.MYCELIUM, 3), 3, 5, 0.05f));
		event.getGenericTrades().add(new BasicItemListing(new ItemStack(Items.EMERALD),

				new ItemStack(Items.SWEET_BERRIES, 6), 4, 5, 0.05f));
		event.getGenericTrades().add(new BasicItemListing(new ItemStack(Items.EMERALD),

				new ItemStack(Items.SUSPICIOUS_STEW), 1, 5, 0.05f));
		event.getGenericTrades().add(new BasicItemListing(new ItemStack(Items.EMERALD, 2),

				new ItemStack(Items.GOLDEN_CARROT, 16), 12, 5, 0.05f));
		event.getGenericTrades().add(new BasicItemListing(new ItemStack(Items.EMERALD, 3),

				new ItemStack(Items.GOLDEN_APPLE, 5), 12, 5, 0.05f));
		event.getGenericTrades().add(new BasicItemListing(new ItemStack(Items.EMERALD, 3),

				new ItemStack(Items.ENCHANTED_GOLDEN_APPLE), 6, 5, 0.05f));
		event.getGenericTrades().add(new BasicItemListing(new ItemStack(Items.EMERALD),

				new ItemStack(Items.SKELETON_SKULL), 2, 5, 0.05f));
		event.getGenericTrades().add(new BasicItemListing(new ItemStack(Items.EMERALD),

				new ItemStack(BloodEyeModItems.DYNAMITE_BOMB.get(), 8), 2, 5, 0.05f));
		event.getGenericTrades().add(new BasicItemListing(new ItemStack(Items.EMERALD),

				new ItemStack(Items.CREEPER_HEAD), 2, 5, 0.05f));
		event.getGenericTrades().add(new BasicItemListing(new ItemStack(Items.EMERALD),

				new ItemStack(Items.EXPERIENCE_BOTTLE, 16), 1, 5, 0.05f));
		event.getGenericTrades().add(new BasicItemListing(new ItemStack(Items.EMERALD),

				new ItemStack(Items.END_CRYSTAL), 4, 5, 0.05f));
		event.getGenericTrades().add(new BasicItemListing(new ItemStack(Items.EMERALD),

				new ItemStack(Blocks.NOTE_BLOCK, 4), 6, 5, 0.05f));
		event.getGenericTrades().add(new BasicItemListing(new ItemStack(Items.EMERALD),

				new ItemStack(Items.GLOW_BERRIES, 4), 8, 5, 0.05f));
		event.getGenericTrades().add(new BasicItemListing(new ItemStack(Items.EMERALD),

				new ItemStack(BloodEyeModBlocks.POISON_IVY.get(), 3), 4, 5, 0.05f));
		event.getGenericTrades().add(new BasicItemListing(new ItemStack(Items.EMERALD, 2),

				new ItemStack(Items.DIAMOND), 9, 5, 0.05f));
		event.getGenericTrades().add(new BasicItemListing(new ItemStack(Items.EMERALD, 2),

				new ItemStack(BloodEyeModBlocks.C4.get(), 16), 4, 5, 0.05f));
		event.getGenericTrades().add(new BasicItemListing(new ItemStack(Items.EMERALD),

				new ItemStack(Blocks.BOOKSHELF, 16), 2, 5, 0.05f));
		event.getGenericTrades().add(new BasicItemListing(new ItemStack(Items.EMERALD, 4),

				new ItemStack(Blocks.ENCHANTING_TABLE), 1, 5, 0.05f));
		event.getGenericTrades().add(new BasicItemListing(new ItemStack(Items.EMERALD),

				new ItemStack(Items.SADDLE), 2, 5, 0.05f));
		event.getGenericTrades().add(new BasicItemListing(new ItemStack(Items.EMERALD, 2),

				new ItemStack(BloodEyeModBlocks.CHOCOLATE_BLOCK.get(), 4), 4, 5, 0.05f));
		event.getGenericTrades().add(new BasicItemListing(new ItemStack(Items.EMERALD, 2),

				new ItemStack(BloodEyeModBlocks.CHEESE_BLOCK.get(), 4), 6, 5, 0.05f));
		event.getGenericTrades().add(new BasicItemListing(new ItemStack(Items.EMERALD, 24),

				new ItemStack(BloodEyeModItems.SWORD_TEMP.get()), 1, 5, 0.05f));
		event.getGenericTrades().add(new BasicItemListing(new ItemStack(Items.EMERALD, 3),

				new ItemStack(BloodEyeModItems.CANNONBALL_BOMB.get(), 3), 6, 5, 0.05f));
		event.getGenericTrades().add(new BasicItemListing(new ItemStack(Items.EMERALD, 4),

				new ItemStack(Blocks.SPONGE, 2), 6, 5, 0.05f));
	}

	@SubscribeEvent
	public static void registerTrades(VillagerTradesEvent event) {
		if (event.getType() == VillagerProfession.MASON) {
			event.getTrades().get(1).add(new BasicItemListing(new ItemStack(Items.EMERALD),

					new ItemStack(Blocks.BRICKS, 5), 10, 2, 0.05f));
			event.getTrades().get(1).add(new BasicItemListing(new ItemStack(Items.BRICK, 10),

					new ItemStack(Items.EMERALD), 16, 1, 0.05f));
			event.getTrades().get(3).add(new BasicItemListing(new ItemStack(Blocks.NETHERRACK, 32), new ItemStack(Items.EMERALD, 3), new ItemStack(Blocks.NETHER_BRICKS, 32), 8, 15, 0.05f));
			event.getTrades().get(2).add(new BasicItemListing(new ItemStack(Blocks.DEEPSLATE, 20),

					new ItemStack(Items.EMERALD), 16, 10, 0.05f));
			event.getTrades().get(3).add(new BasicItemListing(new ItemStack(Blocks.OBSIDIAN, 4),

					new ItemStack(Items.EMERALD), 16, 10, 0.05f));
			event.getTrades().get(3).add(new BasicItemListing(new ItemStack(Blocks.DRIPSTONE_BLOCK, 20),

					new ItemStack(Items.EMERALD, 2), 10, 15, 0.05f));
			event.getTrades().get(1).add(new BasicItemListing(new ItemStack(Blocks.COBBLESTONE, 64),

					new ItemStack(Items.EMERALD), 6, 1, 0f));
			event.getTrades().get(1).add(new BasicItemListing(new ItemStack(Blocks.SANDSTONE, 64),

					new ItemStack(Items.EMERALD), 6, 1, 0f));
			event.getTrades().get(4).add(new BasicItemListing(new ItemStack(Blocks.CRYING_OBSIDIAN, 4),

					new ItemStack(Items.EMERALD, 3), 16, 35, 0.05f));
			event.getTrades().get(3).add(new BasicItemListing(new ItemStack(Items.EMERALD, 2),

					new ItemStack(Blocks.POLISHED_BLACKSTONE_BRICKS, 12), 16, 15, 0.05f));
			event.getTrades().get(3).add(new BasicItemListing(new ItemStack(Blocks.MOSSY_COBBLESTONE, 32),

					new ItemStack(Items.EMERALD), 10, 5, 0.0125f));
			event.getTrades().get(4).add(new BasicItemListing(new ItemStack(Blocks.PURPUR_BLOCK, 16),

					new ItemStack(Items.EMERALD), 8, 25, 0f));
			event.getTrades().get(4).add(new BasicItemListing(new ItemStack(Blocks.STONECUTTER),

					new ItemStack(Items.EMERALD), 1, 35, 0f));
			event.getTrades().get(3).add(new BasicItemListing(new ItemStack(Blocks.BASALT, 32),

					new ItemStack(Items.EMERALD), 8, 20, 0.05f));
			event.getTrades().get(5).add(new BasicItemListing(new ItemStack(Items.EMERALD, 2),

					new ItemStack(Blocks.LODESTONE), 4, 35, 0.05f));
			event.getTrades().get(1).add(new BasicItemListing(new ItemStack(Items.FLINT, 16),

					new ItemStack(Items.EMERALD), 24, 2, 0.05f));
			event.getTrades().get(2).add(new BasicItemListing(new ItemStack(Items.EMERALD),

					new ItemStack(BloodEyeModBlocks.SANDSTONE_BRICKS.get(), 32), 12, 10, 0.05f));
			event.getTrades().get(5).add(new BasicItemListing(new ItemStack(Items.EMERALD, 3),

					new ItemStack(BloodEyeModBlocks.OBSIDIAN_BRICKS.get(), 16), 6, 30, 0.05f));
		}
		if (event.getType() == VillagerProfession.SHEPHERD) {
			event.getTrades().get(2).add(new BasicItemListing(new ItemStack(Items.SHEARS),

					new ItemStack(Items.EMERALD), 3, 15, 0f));
			event.getTrades().get(1).add(new BasicItemListing(new ItemStack(Items.STRING, 16),

					new ItemStack(Items.EMERALD), 8, 2, 0.05f));
			event.getTrades().get(3).add(new BasicItemListing(new ItemStack(Blocks.HAY_BLOCK, 3),

					new ItemStack(Items.EMERALD, 4), 8, 10, 0.05f));
			event.getTrades().get(4).add(new BasicItemListing(new ItemStack(Items.EMERALD),

					new ItemStack(Items.ITEM_FRAME, 4), 12, 30, 0.05f));
			event.getTrades().get(5).add(new BasicItemListing(new ItemStack(Items.EMERALD), new ItemStack(Items.ITEM_FRAME, 4), new ItemStack(Items.GLOW_ITEM_FRAME, 4), 6, 40, 0.05f));
			event.getTrades().get(1).add(new BasicItemListing(new ItemStack(Items.WHEAT, 16),

					new ItemStack(Items.EMERALD), 8, 5, 0.05f));
			event.getTrades().get(4).add(new BasicItemListing(new ItemStack(Blocks.PINK_WOOL, 18),

					new ItemStack(Items.EMERALD, 2), 16, 15, 0.05f));
			event.getTrades().get(3).add(new BasicItemListing(new ItemStack(Blocks.LOOM),

					new ItemStack(Items.EMERALD, 2), 3, 30, 0f));
		}
		if (event.getType() == VillagerProfession.CLERIC) {
			event.getTrades().get(3).add(new BasicItemListing(new ItemStack(Items.SLIME_BALL, 3),

					new ItemStack(Items.EMERALD), 12, 20, 0.05f));
			event.getTrades().get(2).add(new BasicItemListing(new ItemStack(Items.BLAZE_ROD),

					new ItemStack(Items.EMERALD), 8, 20, 0f));
			event.getTrades().get(4).add(new BasicItemListing(new ItemStack(Items.GUNPOWDER, 16),

					new ItemStack(Items.EMERALD), 8, 20, 0.05f));
			event.getTrades().get(4).add(new BasicItemListing(new ItemStack(Items.REDSTONE, 16),

					new ItemStack(Blocks.EMERALD_BLOCK), 8, 25, 0.05f));
			event.getTrades().get(5).add(new BasicItemListing(new ItemStack(Items.GHAST_TEAR, 4),

					new ItemStack(Items.EMERALD, 4), 6, 40, 0f));
			event.getTrades().get(2).add(new BasicItemListing(new ItemStack(Items.EXPERIENCE_BOTTLE, 3),

					new ItemStack(Items.EMERALD), 3, 60, 0.05f));
			event.getTrades().get(4).add(new BasicItemListing(new ItemStack(Items.GLOW_INK_SAC, 3),

					new ItemStack(Items.EMERALD), 20, 20, 0.05f));
			event.getTrades().get(1).add(new BasicItemListing(new ItemStack(Items.SPIDER_EYE, 12),

					new ItemStack(Items.EMERALD), 16, 2, 0.05f));
			event.getTrades().get(3).add(new BasicItemListing(new ItemStack(Items.EMERALD),

					new ItemStack(Items.FERMENTED_SPIDER_EYE, 3), 16, 20, 0.05f));
			event.getTrades().get(5).add(new BasicItemListing(new ItemStack(Items.NETHER_STAR),

					new ItemStack(Blocks.EMERALD_BLOCK, 32), 1, 100, 0f));
			event.getTrades().get(4).add(new BasicItemListing(new ItemStack(Items.EMERALD, 3),

					new ItemStack(Blocks.SCULK, 10), 6, 45, 0.05f));
			event.getTrades().get(1).add(new BasicItemListing(new ItemStack(BloodEyeModItems.COIN.get(), 6),

					new ItemStack(Items.EMERALD), 120, 5, 0.05f));
			event.getTrades().get(1).add(new BasicItemListing(new ItemStack(Items.EMERALD),

					new ItemStack(BloodEyeModItems.COIN.get(), 5), 30, 5, 0.05f));
		}
		if (event.getType() == VillagerProfession.CARTOGRAPHER) {
			event.getTrades().get(1).add(new BasicItemListing(new ItemStack(Items.MAP, 8),

					new ItemStack(Items.EMERALD, 3), 12, 5, 0.05f));
			event.getTrades().get(5).add(new BasicItemListing(new ItemStack(Items.PIGLIN_BANNER_PATTERN),

					new ItemStack(Blocks.EMERALD_BLOCK, 8), 2, 50, 0f));
			event.getTrades().get(3).add(new BasicItemListing(new ItemStack(Items.RECOVERY_COMPASS),

					new ItemStack(Blocks.EMERALD_BLOCK), 2, 40, 0.05f));
			event.getTrades().get(4).add(new BasicItemListing(new ItemStack(Items.COMPASS), new ItemStack(Items.EMERALD, 16), new ItemStack(Items.RECOVERY_COMPASS), 3, 40, 0.05f));
			event.getTrades().get(4).add(new BasicItemListing(new ItemStack(Items.CLOCK),

					new ItemStack(Items.EMERALD, 2), 4, 25, 0.05f));
		}
		if (event.getType() == VillagerProfession.ARMORER) {
			event.getTrades().get(3).add(new BasicItemListing(new ItemStack(Items.EMERALD, 4),

					new ItemStack(Items.TURTLE_HELMET), 4, 25, 0.05f));
			event.getTrades().get(2).add(new BasicItemListing(new ItemStack(Items.EMERALD),

					new ItemStack(Items.IRON_INGOT, 3), 12, 5, 0.05f));
			event.getTrades().get(4).add(new BasicItemListing(new ItemStack(Blocks.ANVIL),

					new ItemStack(Items.EMERALD, 6), 2, 30, 0.05f));
			event.getTrades().get(3).add(new BasicItemListing(new ItemStack(Items.COPPER_INGOT, 4),

					new ItemStack(Items.EMERALD), 10, 20, 0.05f));
			event.getTrades().get(5).add(new BasicItemListing(new ItemStack(Items.EMERALD, 64),

					new ItemStack(Items.ELYTRA), 1, 35, 0f));
			event.getTrades().get(4).add(new BasicItemListing(new ItemStack(Items.ELYTRA),

					new ItemStack(Items.EMERALD, 32), 4, 50, 0f));
			event.getTrades().get(3).add(new BasicItemListing(new ItemStack(Items.EMERALD, 5),

					new ItemStack(Items.GOLDEN_HELMET), 12, 25, 0.05f));
			event.getTrades().get(3).add(new BasicItemListing(new ItemStack(Items.EMERALD, 9),

					new ItemStack(Items.GOLDEN_CHESTPLATE), 12, 25, 0.05f));
			event.getTrades().get(3).add(new BasicItemListing(new ItemStack(Items.EMERALD, 7),

					new ItemStack(Items.GOLDEN_LEGGINGS), 12, 25, 0.05f));
			event.getTrades().get(3).add(new BasicItemListing(new ItemStack(Items.EMERALD, 4),

					new ItemStack(Items.GOLDEN_BOOTS), 12, 25, 0.05f));
		}
		if (event.getType() == VillagerProfession.BUTCHER) {
			event.getTrades().get(1).add(new BasicItemListing(new ItemStack(Items.EMERALD),

					new ItemStack(Blocks.CANDLE, 16), 12, 5, 0.05f));
			event.getTrades().get(1).add(new BasicItemListing(new ItemStack(Items.LEATHER, 12),

					new ItemStack(Items.EMERALD), 12, 10, 0.05f));
			event.getTrades().get(3).add(new BasicItemListing(new ItemStack(Items.EMERALD),

					new ItemStack(Items.LEATHER, 6), 8, 5, 0.05f));
			event.getTrades().get(4).add(new BasicItemListing(new ItemStack(Items.EMERALD),

					new ItemStack(Items.LEATHER_HELMET), 10, 20, 0.05f));
			event.getTrades().get(4).add(new BasicItemListing(new ItemStack(Items.EMERALD, 3),

					new ItemStack(Items.LEATHER_CHESTPLATE), 10, 20, 0.05f));
			event.getTrades().get(4).add(new BasicItemListing(new ItemStack(Items.EMERALD, 2),

					new ItemStack(Items.LEATHER_LEGGINGS), 10, 20, 0.05f));
			event.getTrades().get(4).add(new BasicItemListing(new ItemStack(Items.EMERALD),

					new ItemStack(Items.LEATHER_BOOTS), 10, 20, 0.05f));
			event.getTrades().get(3).add(new BasicItemListing(new ItemStack(Items.IRON_AXE),

					new ItemStack(Items.EMERALD, 3), 4, 25, 0.05f));
			event.getTrades().get(5).add(new BasicItemListing(new ItemStack(Items.DIAMOND_AXE),

					new ItemStack(Items.EMERALD, 16), 1, 50, 0.05f));
			event.getTrades().get(3).add(new BasicItemListing(new ItemStack(Items.FLINT_AND_STEEL),

					new ItemStack(Items.EMERALD, 2), 4, 20, 0.05f));
		}
		if (event.getType() == VillagerProfession.FISHERMAN) {
			event.getTrades().get(1).add(new BasicItemListing(new ItemStack(Items.FISHING_ROD),

					new ItemStack(Items.EMERALD), 2, 5, 0.05f));
			event.getTrades().get(2).add(new BasicItemListing(new ItemStack(Items.BUCKET),

					new ItemStack(Items.EMERALD), 8, 10, 0.05f));
			event.getTrades().get(3).add(new BasicItemListing(new ItemStack(Items.EMERALD, 2),

					new ItemStack(Items.WATER_BUCKET), 4, 10, 0.05f));
			event.getTrades().get(5).add(new BasicItemListing(new ItemStack(Items.EMERALD, 5),

					new ItemStack(Items.TURTLE_HELMET), 2, 30, 0.05f));
			event.getTrades().get(4).add(new BasicItemListing(new ItemStack(Items.EMERALD),

					new ItemStack(Items.SCUTE, 2), 4, 25, 0.05f));
			event.getTrades().get(5).add(new BasicItemListing(new ItemStack(Items.EMERALD, 27),

					new ItemStack(Items.NAUTILUS_SHELL), 2, 50, 0f));
		}
		if (event.getType() == BloodEyeModVillagerProfessions.ENGINEER.get()) {
			event.getTrades().get(1).add(new BasicItemListing(new ItemStack(Items.REDSTONE, 16),

					new ItemStack(Items.EMERALD, 5), 4, 10, 0.05f));
			event.getTrades().get(2).add(new BasicItemListing(new ItemStack(Items.EMERALD, 5),

					new ItemStack(Items.REDSTONE, 8), 8, 10, 0.05f));
			event.getTrades().get(3).add(new BasicItemListing(new ItemStack(Items.EMERALD, 16),

					new ItemStack(Blocks.TNT, 32), 2, 30, 0f));
			event.getTrades().get(4).add(new BasicItemListing(new ItemStack(Items.EMERALD, 16),

					new ItemStack(BloodEyeModBlocks.C4.get(), 32), 2, 35, 0.05f));
			event.getTrades().get(1).add(new BasicItemListing(new ItemStack(Items.IRON_INGOT, 5),

					new ItemStack(Items.EMERALD, 4), 8, 10, 0.05f));
			event.getTrades().get(2).add(new BasicItemListing(new ItemStack(Items.COPPER_INGOT, 5),

					new ItemStack(Items.EMERALD, 4), 8, 20, 0.05f));
			event.getTrades().get(2).add(new BasicItemListing(new ItemStack(Items.EMERALD, 2),

					new ItemStack(Blocks.PISTON), 12, 25, 0.05f));
			event.getTrades().get(2).add(new BasicItemListing(new ItemStack(Items.EMERALD, 2),

					new ItemStack(Blocks.NOTE_BLOCK, 5), 12, 20, 0.05f));
			event.getTrades().get(3).add(new BasicItemListing(new ItemStack(Items.EMERALD, 2),

					new ItemStack(Blocks.STICKY_PISTON, 3), 5, 30, 0.05f));
			event.getTrades().get(2).add(new BasicItemListing(new ItemStack(Items.SLIME_BALL),

					new ItemStack(Items.EMERALD, 5), 7, 30, 0.05f));
			event.getTrades().get(2).add(new BasicItemListing(new ItemStack(Items.EMERALD),

					new ItemStack(BloodEyeModItems.TRANSISTOR.get(), 2), 16, 25, 0.05f));
			event.getTrades().get(1).add(new BasicItemListing(new ItemStack(BloodEyeModItems.TRANSISTOR.get(), 3),

					new ItemStack(Items.EMERALD), 14, 10, 0.05f));
			event.getTrades().get(3).add(new BasicItemListing(new ItemStack(Items.EMERALD, 3),

					new ItemStack(Blocks.POWERED_RAIL, 16), 8, 25, 0.05f));
			event.getTrades().get(3).add(new BasicItemListing(new ItemStack(Blocks.RAIL, 32),

					new ItemStack(Items.EMERALD, 5), 5, 20, 0f));
			event.getTrades().get(2).add(new BasicItemListing(new ItemStack(Items.EMERALD, 4),

					new ItemStack(Blocks.REDSTONE_LAMP, 8), 16, 20, 0.05f));
			event.getTrades().get(2).add(new BasicItemListing(new ItemStack(Items.EMERALD, 4),

					new ItemStack(Blocks.DISPENSER, 6), 10, 25, 0.05f));
			event.getTrades().get(2).add(new BasicItemListing(new ItemStack(Items.EMERALD, 4),

					new ItemStack(Blocks.DROPPER, 6), 10, 25, 0.05f));
			event.getTrades().get(4).add(new BasicItemListing(new ItemStack(Items.EMERALD, 4),

					new ItemStack(Blocks.OBSERVER, 4), 10, 30, 0.05f));
			event.getTrades().get(3).add(new BasicItemListing(new ItemStack(Items.EMERALD, 2),

					new ItemStack(Blocks.HOPPER), 10, 20, 0.05f));
			event.getTrades().get(1).add(new BasicItemListing(new ItemStack(Items.EMERALD, 5),

					new ItemStack(Blocks.DAYLIGHT_DETECTOR, 2), 4, 15, 0.05f));
			event.getTrades().get(5).add(new BasicItemListing(new ItemStack(Items.EMERALD, 3),

					new ItemStack(Blocks.SCULK_SENSOR), 6, 50, 0.05f));
			event.getTrades().get(1).add(new BasicItemListing(new ItemStack(Items.EMERALD),

					new ItemStack(Blocks.TRIPWIRE_HOOK, 6), 6, 10, 0.05f));
			event.getTrades().get(1).add(new BasicItemListing(new ItemStack(Items.EMERALD),

					new ItemStack(Items.REPEATER, 2), 24, 10, 0.05f));
			event.getTrades().get(2).add(new BasicItemListing(new ItemStack(Items.EMERALD),

					new ItemStack(Items.COMPARATOR), 24, 15, 0.05f));
			event.getTrades().get(1).add(new BasicItemListing(new ItemStack(Blocks.REDSTONE_TORCH, 8),

					new ItemStack(Items.EMERALD), 4, 10, 0.05f));
			event.getTrades().get(1).add(new BasicItemListing(new ItemStack(Blocks.LEVER, 16),

					new ItemStack(Items.EMERALD), 4, 10, 0.05f));
			event.getTrades().get(1).add(new BasicItemListing(new ItemStack(Items.STRING, 16),

					new ItemStack(Items.EMERALD), 5, 15, 0.05f));
			event.getTrades().get(3).add(new BasicItemListing(new ItemStack(Items.GLOWSTONE_DUST, 16),

					new ItemStack(Items.EMERALD), 6, 25, 0.05f));
			event.getTrades().get(1).add(new BasicItemListing(new ItemStack(Items.REPEATER, 2),

					new ItemStack(Items.EMERALD), 16, 10, 0.05f));
			event.getTrades().get(4).add(new BasicItemListing(new ItemStack(Items.EMERALD, 4),

					new ItemStack(Items.GUNPOWDER, 16), 4, 30, 0f));
			event.getTrades().get(1).add(new BasicItemListing(new ItemStack(Blocks.STONE, 16),

					new ItemStack(Items.EMERALD, 4), 8, 15, 0.05f));
			event.getTrades().get(1).add(new BasicItemListing(new ItemStack(Items.COAL, 8),

					new ItemStack(Items.EMERALD, 4), 8, 15, 0.05f));
			event.getTrades().get(3).add(new BasicItemListing(new ItemStack(Items.QUARTZ, 6),

					new ItemStack(Items.EMERALD, 4), 10, 25, 0.05f));
		}
		if (event.getType() == BloodEyeModVillagerProfessions.BANKER.get()) {
			event.getTrades().get(1).add(new BasicItemListing(new ItemStack(BloodEyeModItems.COIN.get(), 16),

					new ItemStack(Items.EMERALD), 100, 5, 0f));
			event.getTrades().get(1).add(new BasicItemListing(new ItemStack(Items.EMERALD),

					new ItemStack(BloodEyeModItems.COIN.get(), 12), 100, 5, 0f));
			event.getTrades().get(3).add(new BasicItemListing(new ItemStack(Items.DIAMOND),

					new ItemStack(Items.EMERALD, 32), 100, 10, 0f));
		}
	}
}
