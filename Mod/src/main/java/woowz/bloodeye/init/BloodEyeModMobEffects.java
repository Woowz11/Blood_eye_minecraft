
/*
 *	MCreator note: This file will be REGENERATED on each build.
 */
package woowz.bloodeye.init;

import woowz.bloodeye.potion.ElectricityMobEffect;
import woowz.bloodeye.BloodEyeMod;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;

import net.minecraft.world.effect.MobEffect;

public class BloodEyeModMobEffects {
	public static final DeferredRegister<MobEffect> REGISTRY = DeferredRegister.create(ForgeRegistries.MOB_EFFECTS, BloodEyeMod.MODID);
	public static final RegistryObject<MobEffect> ELECTRIC_SHOCK = REGISTRY.register("electric_shock", () -> new ElectricityMobEffect());
}
