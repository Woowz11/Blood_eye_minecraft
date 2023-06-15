package woowz.bloodeye.procedures;

import woowz.bloodeye.init.BloodEyeModItems;
import woowz.bloodeye.init.BloodEyeModBlocks;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.core.BlockPos;

public class NoteDataBlockPlusOnBlockRightClickedProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z) {
		world.setBlock(new BlockPos(x, y, z), BloodEyeModBlocks.NOTE_DATA_BLOCK.get().defaultBlockState(), 3);
		if (world instanceof Level _level && !_level.isClientSide()) {
			ItemEntity entityToSpawn = new ItemEntity(_level, (x + 0.5), (y + 1.5), (z + 0.5), new ItemStack(BloodEyeModItems.DATA_DISKETTE_PLUS.get()));
			entityToSpawn.setPickUpDelay(20);
			_level.addFreshEntity(entityToSpawn);
		}
	}
}
