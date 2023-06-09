package woowz.bloodeye.procedures;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;
import net.minecraft.network.chat.Component;
import net.minecraft.commands.CommandSourceStack;

import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.arguments.DoubleArgumentType;

public class MathexpprocedureProcedure {
	public static void execute(CommandContext<CommandSourceStack> arguments, Entity entity) {
		if (entity == null)
			return;
		if (entity instanceof Player _player && !_player.level.isClientSide())
			_player.displayClientMessage(
					Component.literal(((DoubleArgumentType.getDouble(arguments, "i") + ""
							+ (((((((((("" + DoubleArgumentType.getDouble(arguments, "exposure")).replace("9", "\u2079")).replace("8", "\u2078")).replace("7", "\u2077")).replace("6", "\u2076")).replace("5", "\u2075")).replace("4", "\u2074"))
									.replace("3", "\u00B3")).replace("2", "\u00B2")).replace("1", "\u00B9")).replace("0", "\u2070"))
							+ "" + (" = " + Math.pow(DoubleArgumentType.getDouble(arguments, "i"), DoubleArgumentType.getDouble(arguments, "exposure"))))),
					(false));
	}
}
