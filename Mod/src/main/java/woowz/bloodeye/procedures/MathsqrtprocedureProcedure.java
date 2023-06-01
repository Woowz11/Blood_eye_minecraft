package woowz.bloodeye.procedures;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;
import net.minecraft.network.chat.Component;
import net.minecraft.commands.CommandSourceStack;

import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.arguments.DoubleArgumentType;

public class MathsqrtprocedureProcedure {
	public static void execute(CommandContext<CommandSourceStack> arguments, Entity entity) {
		if (entity == null)
			return;
		if (entity instanceof Player _player && !_player.level.isClientSide())
			_player.displayClientMessage(Component.literal(("Result: " + Math.pow(DoubleArgumentType.getDouble(arguments, "i"), DoubleArgumentType.getDouble(arguments, "base") == 0 ? 0 : 1 / DoubleArgumentType.getDouble(arguments, "base")))),
					(false));
		if (entity instanceof Player _player && !_player.level.isClientSide())
			_player.displayClientMessage(Component.literal(("-----------Result: " + (DoubleArgumentType.getDouble(arguments, "base") == 0 ? 0 : 1 / DoubleArgumentType.getDouble(arguments, "base")))), (false));
	}
}
