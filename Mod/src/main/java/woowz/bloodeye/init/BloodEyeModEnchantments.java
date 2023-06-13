
/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package woowz.bloodeye.init;

import woowz.bloodeye.enchantment.CurseFragilityEnchantment;
import woowz.bloodeye.enchantment.CurseExplosionEnchantment;
import woowz.bloodeye.enchantment.BigStepEnchantment;
import woowz.bloodeye.BloodEyeMod;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;

import net.minecraft.world.item.enchantment.Enchantment;

public class BloodEyeModEnchantments {
	public static final DeferredRegister<Enchantment> REGISTRY = DeferredRegister.create(ForgeRegistries.ENCHANTMENTS, BloodEyeMod.MODID);
	public static final RegistryObject<Enchantment> EXPLOSIVITY = REGISTRY.register("explosivity", () -> new CurseExplosionEnchantment());
	public static final RegistryObject<Enchantment> FRAGILITY = REGISTRY.register("fragility", () -> new CurseFragilityEnchantment());
	public static final RegistryObject<Enchantment> BIG_STEP = REGISTRY.register("big_step", () -> new BigStepEnchantment());
}
