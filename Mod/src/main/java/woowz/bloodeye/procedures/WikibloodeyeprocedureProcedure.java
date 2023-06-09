package woowz.bloodeye.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.CommandSource;

public class WikibloodeyeprocedureProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		{
			Entity _ent = entity;
			if (!_ent.level.isClientSide() && _ent.getServer() != null) {
				_ent.getServer().getCommands().performPrefixedCommand(
						new CommandSourceStack(CommandSource.NULL, _ent.position(), _ent.getRotationVector(), _ent.level instanceof ServerLevel ? (ServerLevel) _ent.level : null, 4, _ent.getName().getString(), _ent.getDisplayName(),
								_ent.level.getServer(), _ent),
						"/tellraw @p {\"text\":\"\u00A7n\u00A7eRus\",\"clickEvent\":{\"action\":\"open_url\",\"value\":\"https://blood-eye-minecraft-mod.fandom.com/ru/wiki/Blood_eye_%D0%BC%D0%B0%D0%B9%D0%BD%D0%BA%D1%80%D0%B0%D1%84%D1%82_mod_%D0%92%D0%B8%D0%BA%D0%B8\"}}");
			}
		}
	}
}
