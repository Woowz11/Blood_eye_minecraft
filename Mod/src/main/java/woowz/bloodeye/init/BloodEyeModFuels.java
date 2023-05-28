
/*
 *	MCreator note: This file will be REGENERATED on each build.
 */
package woowz.bloodeye.init;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.event.furnace.FurnaceFuelBurnTimeEvent;

import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.item.ItemStack;

@Mod.EventBusSubscriber
public class BloodEyeModFuels {
	@SubscribeEvent
	public static void furnaceFuelBurnTimeEvent(FurnaceFuelBurnTimeEvent event) {
		ItemStack itemstack = event.getItemStack();
		if (itemstack.getItem() == Blocks.SOUL_TORCH.asItem())
			event.setBurnTime(150);
		else if (itemstack.getItem() == Blocks.TORCH.asItem())
			event.setBurnTime(150);
	}
}
