
/*
 *	MCreator note: This file will be REGENERATED on each build.
 */
package woowz.bloodeye.init;

import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;

import net.minecraft.world.level.block.ComposterBlock;
import net.minecraft.world.item.Items;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD)
public class BloodEyeModCompostableItems {
	@SubscribeEvent
	public static void addComposterItems(FMLCommonSetupEvent event) {
		ComposterBlock.COMPOSTABLES.put(Items.ROTTEN_FLESH, 0.5f);
		ComposterBlock.COMPOSTABLES.put(Items.POISONOUS_POTATO, 0.3f);
		ComposterBlock.COMPOSTABLES.put(BloodEyeModBlocks.POISON_IVY.get().asItem(), 0.3f);
	}
}
