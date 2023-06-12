package woowz.bloodeye.procedures;

import woowz.bloodeye.init.BloodEyeModMobEffects;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffectInstance;

public class Sword3electricityprocedureProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		if (!(entity instanceof LivingEntity _livEnt ? _livEnt.hasEffect(BloodEyeModMobEffects.ELECTRIC_SHOCK.get()) : false)) {
			if (entity instanceof LivingEntity _entity && !_entity.level.isClientSide())
				_entity.addEffect(new MobEffectInstance(BloodEyeModMobEffects.ELECTRIC_SHOCK.get(), 300, 2));
		}
	}
}
