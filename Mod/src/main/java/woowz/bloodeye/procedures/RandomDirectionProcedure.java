package woowz.bloodeye.procedures;

import net.minecraft.core.Direction;

public class RandomDirectionProcedure {
	public static Direction execute() {
		Direction result = Direction.NORTH;
		if (Math.random() > 0.75) {
			result = Direction.NORTH;
		} else if (Math.random() > 0.5) {
			result = Direction.SOUTH;
		} else if (Math.random() > 0.25) {
			result = Direction.WEST;
		} else {
			result = Direction.EAST;
		}
		return result;
	}
}
