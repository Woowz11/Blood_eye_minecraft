package woowz.bloodeye.procedures;

import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.tags.BlockTags;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.BlockPos;

public class GetRedstoneSignalzMinusProcedure {
	public static double execute(LevelAccessor world, double x, double y, double z) {
		double x_ = 0;
		double z_ = 0;
		double result = 0;
		BlockState b = Blocks.AIR.defaultBlockState();
		String direction_to_coordinates = "";
		String invert_direction = "";
		x_ = 0;
		z_ = -1;
		direction_to_coordinates = "north";
		invert_direction = "north";
		b = (world.getBlockState(new BlockPos(x + x_, y, z + z_)));
		if (!(b.getMaterial() == net.minecraft.world.level.material.Material.AIR)) {
			if (b.getBlock().getStateDefinition().getProperty("lit") instanceof BooleanProperty _getbp2 && b.getValue(_getbp2)) {
				if ((b.getBlock().getStateDefinition().getProperty("facing") instanceof EnumProperty _getep3 ? b.getValue(_getep3).toString() : "").isEmpty()) {
					result = 15;
				} else {
					if (!((b.getBlock().getStateDefinition().getProperty("facing") instanceof EnumProperty _getep4 ? b.getValue(_getep4).toString() : "").equals(invert_direction))) {
						result = 15;
					}
				}
			} else {
				if ((b.getBlock().getStateDefinition().getProperty("delay") instanceof IntegerProperty _getip5 ? b.getValue(_getip5) : -1) != -1) {
					if ((b.getBlock().getStateDefinition().getProperty("facing") instanceof EnumProperty _getep6 ? b.getValue(_getep6).toString() : "").isEmpty()) {
						if (b.getBlock().getStateDefinition().getProperty("powered") instanceof BooleanProperty _getbp7 && b.getValue(_getbp7)) {
							result = 15;
						}
					} else {
						if ((b.getBlock().getStateDefinition().getProperty("facing") instanceof EnumProperty _getep8 ? b.getValue(_getep8).toString() : "").equals(direction_to_coordinates)) {
							if (b.getBlock().getStateDefinition().getProperty("powered") instanceof BooleanProperty _getbp9 && b.getValue(_getbp9)) {
								result = 15;
							}
						}
					}
				} else {
					if (b.getBlock().getStateDefinition().getProperty("powered") instanceof BooleanProperty _getbp10 && b.getValue(_getbp10)) {
						result = 15;
					}
				}
			}
			if ((b.getBlock().getStateDefinition().getProperty("power") instanceof IntegerProperty _getip11 ? b.getValue(_getip11) : -1) != -1) {
				result = b.getBlock().getStateDefinition().getProperty("power") instanceof IntegerProperty _getip12 ? b.getValue(_getip12) : -1;
			}
			if (b.is(BlockTags.create(new ResourceLocation("blood_eye:always_emit_redstone_15")))) {
				result = 15;
			}
		}
		return result;
	}
}
