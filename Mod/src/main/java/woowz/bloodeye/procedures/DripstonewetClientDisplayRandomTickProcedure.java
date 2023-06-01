package woowz.bloodeye.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.core.particles.ParticleTypes;

public class DripstonewetClientDisplayRandomTickProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z) {
		double i = 0;
		double j = 0;
		i = GetRandomWithMinusProcedure.execute() / 2;
		j = GetRandomWithMinusProcedure.execute() / 2;
		if (Math.random() > 0.8) {
			world.addParticle(ParticleTypes.FALLING_WATER, (x + 0.5 + i), (y + 0.5 + j), (z + 1.1), 0, 0, 0);
		} else if (Math.random() > 0.6) {
			world.addParticle(ParticleTypes.FALLING_WATER, (x + 0.5 + i), (y + 0.5 + j), (z - 0.1), 0, 0, 0);
		} else if (Math.random() > 0.4) {
			world.addParticle(ParticleTypes.FALLING_WATER, (x + 1.1), (y + 0.5 + i), (z + 0.5 + j), 0, 0, 0);
		} else if (Math.random() > 0.2) {
			world.addParticle(ParticleTypes.FALLING_WATER, (x - 0.1), (y + 0.5 + i), (z + 0.5 + j), 0, 0, 0);
		} else {
			world.addParticle(ParticleTypes.FALLING_WATER, (x + 0.5 + i), y, (z + 0.5 + j), 0, 0, 0);
		}
	}
}
