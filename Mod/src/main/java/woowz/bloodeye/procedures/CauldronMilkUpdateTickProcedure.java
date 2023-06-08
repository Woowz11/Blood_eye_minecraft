package woowz.bloodeye.procedures;

import woowz.bloodeye.init.BloodEyeModBlocks;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.core.BlockPos;

public class CauldronMilkUpdateTickProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z) {
		if ((world.getBlockState(new BlockPos(x, y - 0, z))).getMaterial() == net.minecraft.world.level.material.Material.FIRE) {
			if (Math.random() < 0.01) {
				world.setBlock(new BlockPos(x, y, z), BloodEyeModBlocks.CAULDRON_CHEESE.get().defaultBlockState(), 3);
			}
		} else {
			if (Math.random() < 0.001) {
				world.setBlock(new BlockPos(x, y, z), BloodEyeModBlocks.CAULDRON_CHEESE.get().defaultBlockState(), 3);
			}
		}
	}
}
