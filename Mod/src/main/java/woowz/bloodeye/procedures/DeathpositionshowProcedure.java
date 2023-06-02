package woowz.bloodeye.procedures;

import woowz.bloodeye.network.BloodEyeModVariables;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;
import net.minecraft.network.chat.Component;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.commands.CommandSourceStack;

import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.context.CommandContext;

public class DeathpositionshowProcedure {
	public static void execute(CommandContext<CommandSourceStack> arguments, Entity entity) {
		if (entity == null)
			return;
		if (((new Object() {
			public Entity getEntity() {
				try {
					return EntityArgument.getEntity(arguments, "player");
				} catch (CommandSyntaxException e) {
					e.printStackTrace();
					return null;
				}
			}
		}.getEntity()).getCapability(BloodEyeModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new BloodEyeModVariables.PlayerVariables())).death_position_have) {
			if (entity instanceof Player _player && !_player.level.isClientSide())
				_player.displayClientMessage(Component.literal((("Death Player ($) Position: [ ".replace("$", (new Object() {
					public Entity getEntity() {
						try {
							return EntityArgument.getEntity(arguments, "player");
						} catch (CommandSyntaxException e) {
							e.printStackTrace();
							return null;
						}
					}
				}.getEntity()).getDisplayName().getString()) + "" + (("" + ((new Object() {
					public Entity getEntity() {
						try {
							return EntityArgument.getEntity(arguments, "player");
						} catch (CommandSyntaxException e) {
							e.printStackTrace();
							return null;
						}
					}
				}.getEntity()).getCapability(BloodEyeModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new BloodEyeModVariables.PlayerVariables())).death_position_x).replace(".0", "") + " , " + ("" + ((new Object() {
					public Entity getEntity() {
						try {
							return EntityArgument.getEntity(arguments, "player");
						} catch (CommandSyntaxException e) {
							e.printStackTrace();
							return null;
						}
					}
				}.getEntity()).getCapability(BloodEyeModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new BloodEyeModVariables.PlayerVariables())).death_position_y).replace(".0", "") + " , " + ("" + ((new Object() {
					public Entity getEntity() {
						try {
							return EntityArgument.getEntity(arguments, "player");
						} catch (CommandSyntaxException e) {
							e.printStackTrace();
							return null;
						}
					}
				}.getEntity()).getCapability(BloodEyeModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new BloodEyeModVariables.PlayerVariables())).death_position_z).replace(".0", ""))) + " ]")), (false));
		} else {
			if (entity instanceof Player _player && !_player.level.isClientSide())
				_player.displayClientMessage(Component.literal(("\u00A7aPlayer ($) Never Died!".replace("$", (new Object() {
					public Entity getEntity() {
						try {
							return EntityArgument.getEntity(arguments, "player");
						} catch (CommandSyntaxException e) {
							e.printStackTrace();
							return null;
						}
					}
				}.getEntity()).getDisplayName().getString()))), (false));
		}
	}
}
