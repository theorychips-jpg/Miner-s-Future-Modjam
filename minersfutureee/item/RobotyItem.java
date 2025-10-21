
package minersfutureee.item;

import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.Item;

public class RobotyItem extends Item {
	public RobotyItem() {
		super(new Item.Properties().stacksTo(64).fireResistant().rarity(Rarity.COMMON));
	}
}
