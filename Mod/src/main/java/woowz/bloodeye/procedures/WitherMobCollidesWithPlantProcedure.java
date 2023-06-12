package woowz.bloodeye.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.Difficulty;

public class WitherMobCollidesWithPlantProcedure {
	public static void execute(LevelAccessor world, Entity entity) {
		if (entity == null)
			return;
		double ticks = 0;
		if (!(entity instanceof LivingEntity _livEnt ? _livEnt.hasEffect(MobEffects.WITHER) : false)) {
			if (InSurvivalProcedure.execute(entity)) {
				if (!(world.getDifficulty() == Difficulty.PEACEFUL || world.getDifficulty() == Difficulty.EASY)) {
					if (entity instanceof LivingEntity _entity && !_entity.level.isClientSide())
						_entity.addEffect(new MobEffectInstance(MobEffects.WITHER, (int) (world.getDifficulty() == Difficulty.NORMAL ? 100 : 200), 0));
				}
			}
		}
	}
}
