package woowz.bloodeye.procedures;

import woowz.bloodeye.BloodEyeMod;

import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.Entity;
import net.minecraft.core.BlockPos;

public class DripstonewetBlockDestroyedByPlayerProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		if (InSurvivalProcedure.execute(entity)) {
			BloodEyeMod.queueServerWork(1, () -> {
				world.setBlock(new BlockPos(x, y, z), Blocks.WATER.defaultBlockState(), 3);
			});
		}
	}
}
