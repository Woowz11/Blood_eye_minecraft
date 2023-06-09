package woowz.bloodeye.procedures;

import net.minecraft.world.entity.Entity;

public class Sword3YellowLivingEntityIsHitWithToolProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		entity.setSecondsOnFire(3);
	}
}
