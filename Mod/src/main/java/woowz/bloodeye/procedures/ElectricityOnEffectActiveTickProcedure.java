package woowz.bloodeye.procedures;

import woowz.bloodeye.init.BloodEyeModMobEffects;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;

public class ElectricityOnEffectActiveTickProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		{
			Entity _ent = entity;
			_ent.setYRot((float) (entity.getYRot() + ((entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(BloodEyeModMobEffects.ELECTRIC_SHOCK.get()) ? _livEnt.getEffect(BloodEyeModMobEffects.ELECTRIC_SHOCK.get()).getAmplifier() : 0) < 8
					? GetRandomWithMinusProcedure.execute()
							* Math.pow(2, entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(BloodEyeModMobEffects.ELECTRIC_SHOCK.get()) ? _livEnt.getEffect(BloodEyeModMobEffects.ELECTRIC_SHOCK.get()).getAmplifier() : 0)
					: GetRandomWithMinusProcedure.execute() * 64)));
			_ent.setXRot((float) (entity.getXRot() + ((entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(BloodEyeModMobEffects.ELECTRIC_SHOCK.get()) ? _livEnt.getEffect(BloodEyeModMobEffects.ELECTRIC_SHOCK.get()).getAmplifier() : 0) < 8
					? GetRandomWithMinusProcedure.execute()
							* Math.pow(2, entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(BloodEyeModMobEffects.ELECTRIC_SHOCK.get()) ? _livEnt.getEffect(BloodEyeModMobEffects.ELECTRIC_SHOCK.get()).getAmplifier() : 0)
					: GetRandomWithMinusProcedure.execute() * 64)));
			_ent.setYBodyRot(_ent.getYRot());
			_ent.setYHeadRot(_ent.getYRot());
			_ent.yRotO = _ent.getYRot();
			_ent.xRotO = _ent.getXRot();
			if (_ent instanceof LivingEntity _entity) {
				_entity.yBodyRotO = _entity.getYRot();
				_entity.yHeadRotO = _entity.getYRot();
			}
		}
	}
}
