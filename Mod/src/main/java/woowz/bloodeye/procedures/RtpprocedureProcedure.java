package woowz.bloodeye.procedures;

import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.Entity;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.commands.CommandSourceStack;

import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.context.CommandContext;

public class RtpprocedureProcedure {
	public static void execute(LevelAccessor world, CommandContext<CommandSourceStack> arguments) {
		double x_ = 0;
		double z_ = 0;
		x_ = GetRandomWithMinusProcedure.execute() * 30000000;
		z_ = GetRandomWithMinusProcedure.execute() * 30000000;
		{
			Entity _ent = (new Object() {
				public Entity getEntity() {
					try {
						return EntityArgument.getEntity(arguments, "player");
					} catch (CommandSyntaxException e) {
						e.printStackTrace();
						return null;
					}
				}
			}.getEntity());
			_ent.teleportTo(x_, (world.getHeight(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, (int) x_, (int) z_)), z_);
			if (_ent instanceof ServerPlayer _serverPlayer)
				_serverPlayer.connection.teleport(x_, (world.getHeight(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, (int) x_, (int) z_)), z_, _ent.getYRot(), _ent.getXRot());
		}
	}
}
