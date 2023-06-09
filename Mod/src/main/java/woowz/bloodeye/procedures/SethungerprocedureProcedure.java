package woowz.bloodeye.procedures;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.commands.CommandSourceStack;

import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.arguments.DoubleArgumentType;

public class SethungerprocedureProcedure {
	public static void execute(CommandContext<CommandSourceStack> arguments) {
		try {
			for (Entity entityiterator : EntityArgument.getEntities(arguments, "entity")) {
				if (entityiterator instanceof Player _player)
					_player.getFoodData().setFoodLevel((int) (20 - DoubleArgumentType.getDouble(arguments, "hunger")));
			}
		} catch (CommandSyntaxException e) {
			e.printStackTrace();
		}
	}
}
