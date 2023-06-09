package woowz.bloodeye.procedures;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;
import net.minecraft.network.chat.Component;
import net.minecraft.commands.CommandSourceStack;

import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.arguments.DoubleArgumentType;

public class MathlogprocedureProcedure {
	public static void execute(CommandContext<CommandSourceStack> arguments, Entity entity) {
		if (entity == null)
			return;
		double base = 0;
		double i = 0;
		if (entity instanceof Player _player && !_player.level.isClientSide())
			_player.displayClientMessage(Component.literal("\u00A76It works weird."), (false));
		if (DoubleArgumentType.getDouble(arguments, "i") != 1) {
			base = DoubleArgumentType.getDouble(arguments, "base");
			i = DoubleArgumentType.getDouble(arguments, "i");
			if (entity instanceof Player _player && !_player.level.isClientSide())
				_player.displayClientMessage(Component.literal(("Result: " + Math.log((int) Math.log(i) / Math.log(base)))), (false));
		} else {
			if (entity instanceof Player _player && !_player.level.isClientSide())
				_player.displayClientMessage(Component.literal("\u00A7cERROR: The base of the logarithm cannot be 1!"), (false));
		}
	}
}
