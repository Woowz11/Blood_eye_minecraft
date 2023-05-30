package woowz.bloodeye.procedures;

import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.core.BlockPos;

public class PlaceFireProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z) {
		if ((world.getBlockState(new BlockPos(x, y + 0.3, z))).getMaterial() == net.minecraft.world.level.material.Material.AIR && world.getBlockState(new BlockPos(x, y - 0.7, z)).canOcclude()) {
			if ((world.getBlockState(new BlockPos(x, y - 0.7, z))).getBlock() == Blocks.SOUL_SAND || (world.getBlockState(new BlockPos(x, y - 0.7, z))).getBlock() == Blocks.SOUL_SOIL) {
				world.setBlock(new BlockPos(x, y + 0.3, z), Blocks.SOUL_FIRE.defaultBlockState(), 3);
			} else {
				world.setBlock(new BlockPos(x, y + 0.3, z), Blocks.FIRE.defaultBlockState(), 3);
			}
		}
	}
}
