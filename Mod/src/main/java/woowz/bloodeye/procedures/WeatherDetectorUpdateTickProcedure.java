package woowz.bloodeye.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.core.BlockPos;

public class WeatherDetectorUpdateTickProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z) {
		double weather = 0;
		if (world instanceof Level _level)
			_level.updateNeighborsAt(new BlockPos(x + 1, y, z), _level.getBlockState(new BlockPos(x + 1, y, z)).getBlock());
		if (world instanceof Level _level)
			_level.updateNeighborsAt(new BlockPos(x - 1, y, z), _level.getBlockState(new BlockPos(x - 1, y, z)).getBlock());
		if (world instanceof Level _level)
			_level.updateNeighborsAt(new BlockPos(x, y, z + 1), _level.getBlockState(new BlockPos(x, y, z + 1)).getBlock());
		if (world instanceof Level _level)
			_level.updateNeighborsAt(new BlockPos(x, y, z - 1), _level.getBlockState(new BlockPos(x, y, z - 1)).getBlock());
	}
}
