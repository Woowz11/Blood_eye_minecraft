package woowz.bloodeye.procedures;

import woowz.bloodeye.init.BloodEyeModBlocks;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.item.ItemEntity;

public class NoteDataBlockPlusBlockDestroyedByPlayerProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z) {
		if (world instanceof Level _level && !_level.isClientSide()) {
			ItemEntity entityToSpawn = new ItemEntity(_level, x, y, z, new ItemStack(BloodEyeModBlocks.NOTE_DATA_BLOCK.get()));
			entityToSpawn.setPickUpDelay(20);
			_level.addFreshEntity(entityToSpawn);
		}
		if (world instanceof Level _level && !_level.isClientSide()) {
			ItemEntity entityToSpawn = new ItemEntity(_level, x, y, z, new ItemStack(BloodEyeModBlocks.NOTE_DATA_BLOCK_PLUS.get()));
			entityToSpawn.setPickUpDelay(20);
			_level.addFreshEntity(entityToSpawn);
		}
	}
}
