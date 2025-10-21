
package minersfutureee.item;

import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.Item;

public class DrilleItem extends Item {
	public DrilleItem() {
		super(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON));
	}
}
