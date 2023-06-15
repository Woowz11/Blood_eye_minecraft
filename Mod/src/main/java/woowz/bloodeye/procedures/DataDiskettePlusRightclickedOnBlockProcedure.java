package woowz.bloodeye.procedures;

import woowz.bloodeye.init.BloodEyeModBlocks;

import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;
import net.minecraft.core.BlockPos;

public class DataDiskettePlusRightclickedOnBlockProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, BlockState blockstate, Entity entity, ItemStack itemstack) {
		if (entity == null)
			return;
		if (BloodEyeModBlocks.NOTE_DATA_BLOCK.get() == blockstate.getBlock()) {
			world.setBlock(new BlockPos(x, y, z), BloodEyeModBlocks.NOTE_DATA_BLOCK_PLUS.get().defaultBlockState(), 3);
			if (InSurvivalProcedure.execute(entity)) {
				if (entity instanceof Player _player) {
					ItemStack _stktoremove = itemstack;
					_player.getInventory().clearOrCountMatchingItems(p -> _stktoremove.getItem() == p.getItem(), 1, _player.inventoryMenu.getCraftSlots());
				}
			}
		}
	}
}
