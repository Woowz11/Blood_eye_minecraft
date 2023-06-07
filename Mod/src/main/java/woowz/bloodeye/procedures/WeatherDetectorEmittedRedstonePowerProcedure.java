package woowz.bloodeye.procedures;

import net.minecraft.world.level.LevelAccessor;

public class WeatherDetectorEmittedRedstonePowerProcedure {
	public static double execute(LevelAccessor world) {
		if (world.getLevelData().isRaining()) {
			if (world.getLevelData().isThundering()) {
				return 15;
			}
			return 1;
		}
		return 0;
	}
}
