package woowz.bloodeye.procedures;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;
import net.minecraft.network.chat.Component;
import net.minecraft.commands.CommandSourceStack;

import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.arguments.DoubleArgumentType;

public class MathfactprocedureProcedure {
	public static void execute(CommandContext<CommandSourceStack> arguments, Entity entity) {
		if (entity == null)
			return;
		double result = 0;
		double j = 0;
		if (DoubleArgumentType.getDouble(arguments, "i") == 0) {
			result = 1;
		} else {
			result = 1;
			for (int index0 = 0; index0 < (int) (DoubleArgumentType.getDouble(arguments, "i")); index0++) {
				j = j + 1;
				result = result * j;
			}
		}
		if (entity instanceof Player _player && !_player.level.isClientSide())
			_player.displayClientMessage(Component.literal((DoubleArgumentType.getDouble(arguments, "i") + "" + ("! = " + result))), (false));
	}
}
