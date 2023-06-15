
/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package woowz.bloodeye.init;

import woowz.bloodeye.BloodEyeMod;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.resources.ResourceLocation;

public class BloodEyeModSounds {
	public static final DeferredRegister<SoundEvent> REGISTRY = DeferredRegister.create(ForgeRegistries.SOUND_EVENTS, BloodEyeMod.MODID);
	public static final RegistryObject<SoundEvent> DYNOMITE_DROP = REGISTRY.register("dynomite_drop", () -> new SoundEvent(new ResourceLocation("blood_eye", "dynomite_drop")));
	public static final RegistryObject<SoundEvent> PICKUP = REGISTRY.register("pickup", () -> new SoundEvent(new ResourceLocation("blood_eye", "pickup")));
	public static final RegistryObject<SoundEvent> C4_ACTIVATE = REGISTRY.register("c4_activate", () -> new SoundEvent(new ResourceLocation("blood_eye", "c4_activate")));
	public static final RegistryObject<SoundEvent> VASE_BROKEN = REGISTRY.register("vase_broken", () -> new SoundEvent(new ResourceLocation("blood_eye", "vase_broken")));
	public static final RegistryObject<SoundEvent> MUSKET_SHOT = REGISTRY.register("musket_shot", () -> new SoundEvent(new ResourceLocation("blood_eye", "musket_shot")));
	public static final RegistryObject<SoundEvent> NULL = REGISTRY.register("null", () -> new SoundEvent(new ResourceLocation("blood_eye", "null")));
	public static final RegistryObject<SoundEvent> TEST = REGISTRY.register("test", () -> new SoundEvent(new ResourceLocation("blood_eye", "test")));
}
