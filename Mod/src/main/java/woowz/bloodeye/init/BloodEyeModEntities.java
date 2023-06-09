
/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package woowz.bloodeye.init;

import woowz.bloodeye.entity.PirateBombEntity;
import woowz.bloodeye.entity.MushketEntity;
import woowz.bloodeye.entity.DynamitebombEntity;
import woowz.bloodeye.entity.DebugEntityEntity;
import woowz.bloodeye.BloodEyeMod;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;

import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Entity;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD)
public class BloodEyeModEntities {
	public static final DeferredRegister<EntityType<?>> REGISTRY = DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, BloodEyeMod.MODID);
	public static final RegistryObject<EntityType<DynamitebombEntity>> DYNAMITE_BOMB = register("projectile_dynamite_bomb",
			EntityType.Builder.<DynamitebombEntity>of(DynamitebombEntity::new, MobCategory.MISC).setCustomClientFactory(DynamitebombEntity::new).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
	public static final RegistryObject<EntityType<PirateBombEntity>> CANNONBALL_BOMB = register("projectile_cannonball_bomb",
			EntityType.Builder.<PirateBombEntity>of(PirateBombEntity::new, MobCategory.MISC).setCustomClientFactory(PirateBombEntity::new).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
	public static final RegistryObject<EntityType<DebugEntityEntity>> DEBUG_ENTITY = register("debug_entity", EntityType.Builder.<DebugEntityEntity>of(DebugEntityEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true)
			.setTrackingRange(1).setUpdateInterval(3).setCustomClientFactory(DebugEntityEntity::new).fireImmune().sized(0.1f, 0.1f));
	public static final RegistryObject<EntityType<MushketEntity>> MUSKET = register("projectile_musket",
			EntityType.Builder.<MushketEntity>of(MushketEntity::new, MobCategory.MISC).setCustomClientFactory(MushketEntity::new).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));

	private static <T extends Entity> RegistryObject<EntityType<T>> register(String registryname, EntityType.Builder<T> entityTypeBuilder) {
		return REGISTRY.register(registryname, () -> (EntityType<T>) entityTypeBuilder.build(registryname));
	}

	@SubscribeEvent
	public static void init(FMLCommonSetupEvent event) {
		event.enqueueWork(() -> {
			DebugEntityEntity.init();
		});
	}

	@SubscribeEvent
	public static void registerAttributes(EntityAttributeCreationEvent event) {
		event.put(DEBUG_ENTITY.get(), DebugEntityEntity.createAttributes().build());
	}
}
