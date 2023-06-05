package woowz.bloodeye.procedures;

import woowz.bloodeye.init.BloodEyeModEnchantments;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.event.entity.living.LivingEntityUseItemEvent;

import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.ItemStack;
import net.minecraft.util.RandomSource;

import javax.annotation.Nullable;

@Mod.EventBusSubscriber
public class FragilityProcedureProcedure {
	@SubscribeEvent
	public static void onUseItemStart(LivingEntityUseItemEvent.Start event) {
		if (event != null && event.getEntity() != null) {
			execute(event, event.getItem());
		}
	}

	public static void execute(ItemStack itemstack) {
		execute(null, itemstack);
	}

	private static void execute(@Nullable Event event, ItemStack itemstack) {
		if (EnchantmentHelper.getItemEnchantmentLevel(BloodEyeModEnchantments.FRAGILITY.get(), itemstack) != 0 && (itemstack).isDamageableItem()) {
			{
				ItemStack _ist = itemstack;
				if (_ist.hurt((int) Math.round(Math.random() * ((itemstack).getDamageValue() / 8)), RandomSource.create(), null)) {
					_ist.shrink(1);
					_ist.setDamageValue(0);
				}
			}
		}
	}
}
