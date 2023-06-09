package woowz.bloodeye.procedures;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;
import net.minecraft.network.chat.Component;
import net.minecraft.commands.CommandSourceStack;

import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.arguments.DoubleArgumentType;

public class MathdivprocedureProcedure {
	public static void execute(CommandContext<CommandSourceStack> arguments, Entity entity) {
		if (entity == null)
			return;
		if (DoubleArgumentType.getDouble(arguments, "b") != 0) {
			if (entity instanceof Player _player && !_player.level.isClientSide())
				_player.displayClientMessage(Component.literal((DoubleArgumentType.getDouble(arguments, "a") + ""
						+ ((" / " + ((DoubleArgumentType.getDouble(arguments, "b") < 0 ? "(" + (DoubleArgumentType.getDouble(arguments, "b") + ")") : DoubleArgumentType.getDouble(arguments, "b")) + " = ")) + ""
								+ DoubleArgumentType.getDouble(arguments, "a") / DoubleArgumentType.getDouble(arguments, "b")))),
						(false));
		} else {
			if (entity instanceof Player _player && !_player.level.isClientSide())
				_player.displayClientMessage(Component.literal("\u00A7cERROR: You can't divide by 0!"), (false));
		}
	}
}
