
/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package woowz.bloodeye.init;

import woowz.bloodeye.world.features.plants.PoisonIvyFeature;
import woowz.bloodeye.world.features.plants.NetherbushFeature;
import woowz.bloodeye.world.features.ores.DripstonewetFeature;
import woowz.bloodeye.world.features.ores.DirtRockFeature;
import woowz.bloodeye.world.features.ores.DirtBonesFeature;
import woowz.bloodeye.world.features.ores.CobblestoneDirtyFeature;
import woowz.bloodeye.world.features.RockFeature;
import woowz.bloodeye.world.features.Rock3Feature;
import woowz.bloodeye.world.features.Rock2Feature;
import woowz.bloodeye.world.features.MudFeature;
import woowz.bloodeye.world.features.LayingstickFeature;
import woowz.bloodeye.world.features.LayingRockFeature;
import woowz.bloodeye.BloodEyeMod;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.fml.common.Mod;

import net.minecraft.world.level.levelgen.feature.Feature;

@Mod.EventBusSubscriber
public class BloodEyeModFeatures {
	public static final DeferredRegister<Feature<?>> REGISTRY = DeferredRegister.create(ForgeRegistries.FEATURES, BloodEyeMod.MODID);
	public static final RegistryObject<Feature<?>> DRIPSTONE_BLOCK_WET = REGISTRY.register("dripstone_block_wet", DripstonewetFeature::feature);
	public static final RegistryObject<Feature<?>> DIRT_BONES = REGISTRY.register("dirt_bones", DirtBonesFeature::feature);
	public static final RegistryObject<Feature<?>> DIRT_ROCK = REGISTRY.register("dirt_rock", DirtRockFeature::feature);
	public static final RegistryObject<Feature<?>> COBBLESTONE_DIRTY = REGISTRY.register("cobblestone_dirty", CobblestoneDirtyFeature::feature);
	public static final RegistryObject<Feature<?>> POISON_IVY = REGISTRY.register("poison_ivy", PoisonIvyFeature::feature);
	public static final RegistryObject<Feature<?>> NETHER_BUSH = REGISTRY.register("nether_bush", NetherbushFeature::feature);
	public static final RegistryObject<Feature<?>> ROCK = REGISTRY.register("rock", RockFeature::new);
	public static final RegistryObject<Feature<?>> ROCK_2 = REGISTRY.register("rock_2", Rock2Feature::new);
	public static final RegistryObject<Feature<?>> ROCK_3 = REGISTRY.register("rock_3", Rock3Feature::new);
	public static final RegistryObject<Feature<?>> MUD = REGISTRY.register("mud", MudFeature::new);
	public static final RegistryObject<Feature<?>> LAYINGSTICK = REGISTRY.register("layingstick", LayingstickFeature::new);
	public static final RegistryObject<Feature<?>> LAYING_ROCK = REGISTRY.register("laying_rock", LayingRockFeature::new);
}
