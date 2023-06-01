package woowz.bloodeye.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.core.BlockPos;

public class PoisonIvyAdditionalGenerationConditionProcedure {
	public static boolean execute(LevelAccessor world, double x, double y, double z) {
		return world.getBiome(new BlockPos(x, y, z)).value().getBaseTemperature() * 100f > 50 && world.getBiome(new BlockPos(x, y, z)).value().getBaseTemperature() * 100f < 200;
	}
}
