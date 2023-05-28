package woowz.bloodeye.procedures;

import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.core.BlockPos;

public class GetRedstoneSignalxProcedure {
	public static double execute(LevelAccessor world, double x, double y, double z) {
		double x_ = 0;
		double z_ = 0;
		double result = 0;
		BlockState b = Blocks.AIR.defaultBlockState();
		x_ = 1;
		z_ = 0;
		b = (world.getBlockState(new BlockPos(x + x_, y, z + z_)));
		if (b.getBlock().getStateDefinition().getProperty("powered") instanceof BooleanProperty _getbp1 && b.getValue(_getbp1)) {
			result = 16;
		}
		result = b.getBlock().getStateDefinition().getProperty("power") instanceof IntegerProperty _getip2 ? b.getValue(_getip2) : -1;
		return result;
	}
}
