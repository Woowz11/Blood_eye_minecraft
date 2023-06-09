
package woowz.bloodeye.potion;

import woowz.bloodeye.procedures.ElectricityOnEffectActiveTickProcedure;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffect;

public class ElectricityMobEffect extends MobEffect {
	public ElectricityMobEffect() {
		super(MobEffectCategory.HARMFUL, -6684673);
	}

	@Override
	public String getDescriptionId() {
		return "effect.blood_eye.electric_shock";
	}

	@Override
	public void applyEffectTick(LivingEntity entity, int amplifier) {
		ElectricityOnEffectActiveTickProcedure.execute(entity);
	}

	@Override
	public boolean isDurationEffectTick(int duration, int amplifier) {
		return true;
	}
}
