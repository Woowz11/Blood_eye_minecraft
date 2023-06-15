package woowz.bloodeye.procedures;

import woowz.bloodeye.init.BloodEyeModItems;
import woowz.bloodeye.BloodEyeMod;

import net.minecraftforge.items.ItemHandlerHelper;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;

public class DataDiskettePlusRightclickedProcedure {
	public static void execute(LevelAccessor world, Entity entity, ItemStack itemstack) {
		if (entity == null)
			return;
		if (entity instanceof Player _player) {
			ItemStack _stktoremove = itemstack;
			_player.getInventory().clearOrCountMatchingItems(p -> _stktoremove.getItem() == p.getItem(), 1, _player.inventoryMenu.getCraftSlots());
		}
		BloodEyeMod.queueServerWork(5, () -> {
			if (entity instanceof Player _player) {
				ItemStack _setstack = new ItemStack(BloodEyeModItems.DATA_DISKETTE.get());
				_setstack.setCount(1);
				ItemHandlerHelper.giveItemToPlayer(_player, _setstack);
			}
		});
	}
}
