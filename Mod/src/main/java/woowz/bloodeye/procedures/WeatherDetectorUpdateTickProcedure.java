package woowz.bloodeye.procedures;

import woowz.bloodeye.init.BloodEyeModBlocks;

import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.core.BlockPos;

public class WeatherDetectorUpdateTickProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z) {
		double weather = 0;
		world.setBlock(new BlockPos(x, y, z), Blocks.AIR.defaultBlockState(), 3);
		world.setBlock(new BlockPos(x, y, z), BloodEyeModBlocks.WEATHER_DETECTOR.get().defaultBlockState(), 3);
	}
}
