
package woowz.bloodeye.item;

import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.CreativeModeTab;

public class MushketAmmoItem extends Item {
	public MushketAmmoItem() {
		super(new Item.Properties().tab(CreativeModeTab.TAB_COMBAT).stacksTo(32).rarity(Rarity.COMMON));
	}
}
