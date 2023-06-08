package woowz.bloodeye.procedures;

import woowz.bloodeye.init.BloodEyeModItems;

import net.minecraftforge.items.IItemHandlerModifiable;
import net.minecraftforge.common.capabilities.ForgeCapabilities;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;
import net.minecraft.network.chat.Component;

import java.util.concurrent.atomic.AtomicReference;

public class Sword3ToolInHandTickProcedure {
	public static void execute(Entity entity, ItemStack itemstack, double slot) {
		if (entity == null)
			return;
		double i = 0;
		double j = 0;
		ItemStack it = ItemStack.EMPTY;
		if (Math.random() > 0.95) {
			i = Math.round(GetRandomProcedure.execute() * 6);
			j = (itemstack).getDamageValue();
			if (entity instanceof Player _player && !_player.level.isClientSide())
				_player.displayClientMessage(Component.literal(("0" + i)), (false));
			if (i == 0) {
				{
					final int _slotid = (int) slot;
					final ItemStack _setstack = new ItemStack(BloodEyeModItems.SWORD_KARDAZONE.get());
					_setstack.setCount(1);
					entity.getCapability(ForgeCapabilities.ITEM_HANDLER, null).ifPresent(capability -> {
						if (capability instanceof IItemHandlerModifiable _modHandler)
							_modHandler.setStackInSlot(_slotid, _setstack);
					});
				}
			} else if (i == 1) {
				{
					final int _slotid = (int) slot;
					final ItemStack _setstack = new ItemStack(BloodEyeModItems.SWORD_3RED.get());
					_setstack.setCount(1);
					entity.getCapability(ForgeCapabilities.ITEM_HANDLER, null).ifPresent(capability -> {
						if (capability instanceof IItemHandlerModifiable _modHandler)
							_modHandler.setStackInSlot(_slotid, _setstack);
					});
				}
			} else if (i == 2) {
				{
					final int _slotid = (int) slot;
					final ItemStack _setstack = new ItemStack(BloodEyeModItems.SWORD_3CYAN.get());
					_setstack.setCount(1);
					entity.getCapability(ForgeCapabilities.ITEM_HANDLER, null).ifPresent(capability -> {
						if (capability instanceof IItemHandlerModifiable _modHandler)
							_modHandler.setStackInSlot(_slotid, _setstack);
					});
				}
			} else if (i == 3) {
				{
					final int _slotid = (int) slot;
					final ItemStack _setstack = new ItemStack(BloodEyeModItems.SWORD_3_GREEN.get());
					_setstack.setCount(1);
					entity.getCapability(ForgeCapabilities.ITEM_HANDLER, null).ifPresent(capability -> {
						if (capability instanceof IItemHandlerModifiable _modHandler)
							_modHandler.setStackInSlot(_slotid, _setstack);
					});
				}
			} else if (i == 4) {
				{
					final int _slotid = (int) slot;
					final ItemStack _setstack = new ItemStack(BloodEyeModItems.SWORD_3_YELLOW.get());
					_setstack.setCount(1);
					entity.getCapability(ForgeCapabilities.ITEM_HANDLER, null).ifPresent(capability -> {
						if (capability instanceof IItemHandlerModifiable _modHandler)
							_modHandler.setStackInSlot(_slotid, _setstack);
					});
				}
			} else {
				{
					final int _slotid = (int) slot;
					final ItemStack _setstack = new ItemStack(BloodEyeModItems.SWORD_3_PURPLE.get());
					_setstack.setCount(1);
					entity.getCapability(ForgeCapabilities.ITEM_HANDLER, null).ifPresent(capability -> {
						if (capability instanceof IItemHandlerModifiable _modHandler)
							_modHandler.setStackInSlot(_slotid, _setstack);
					});
				}
			}
			it = (new Object() {
				public ItemStack getItemStack(int sltid, Entity entity) {
					AtomicReference<ItemStack> _retval = new AtomicReference<>(ItemStack.EMPTY);
					entity.getCapability(ForgeCapabilities.ITEM_HANDLER, null).ifPresent(capability -> {
						_retval.set(capability.getStackInSlot(sltid).copy());
					});
					return _retval.get();
				}
			}.getItemStack((int) slot, entity));
			(it).setDamageValue((int) j);
			{
				final int _slotid = (int) slot;
				final ItemStack _setstack = it;
				_setstack.setCount(1);
				entity.getCapability(ForgeCapabilities.ITEM_HANDLER, null).ifPresent(capability -> {
					if (capability instanceof IItemHandlerModifiable _modHandler)
						_modHandler.setStackInSlot(_slotid, _setstack);
				});
			}
		}
	}
}
