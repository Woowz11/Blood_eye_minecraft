package woowz.bloodeye.procedures;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;
import net.minecraft.util.RandomSource;
import net.minecraft.util.Mth;
import net.minecraft.network.chat.Component;
import net.minecraft.commands.CommandSourceStack;

import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.arguments.DoubleArgumentType;
import com.mojang.brigadier.arguments.BoolArgumentType;

public class RandomCommandProcedure {
	public static void execute(CommandContext<CommandSourceStack> arguments, Entity entity) {
		if (entity == null)
			return;
		String result = "";
		if (DoubleArgumentType.getDouble(arguments, "min") > DoubleArgumentType.getDouble(arguments, "max")) {
			result = "\u00A7cERROR: Min cannot be greater than Max!";
		} else {
			if (BoolArgumentType.getBool(arguments, "fractional")) {
				result = (("Float.Random( " + DoubleArgumentType.getDouble(arguments, "min")) + "" + (" ; " + (DoubleArgumentType.getDouble(arguments, "max") + " ) = "))) + ""
						+ Mth.nextDouble(RandomSource.create(), DoubleArgumentType.getDouble(arguments, "min"), DoubleArgumentType.getDouble(arguments, "max"));
			} else {
				result = (("Int.Random( " + DoubleArgumentType.getDouble(arguments, "min")) + "" + (" ; " + (DoubleArgumentType.getDouble(arguments, "max") + " ) = "))) + ""
						+ Mth.nextInt(RandomSource.create(), (int) Math.round(DoubleArgumentType.getDouble(arguments, "min")), (int) Math.round(DoubleArgumentType.getDouble(arguments, "max")));
			}
		}
		if (entity instanceof Player _player && !_player.level.isClientSide())
			_player.displayClientMessage(Component.literal(result), (false));
	}
}
