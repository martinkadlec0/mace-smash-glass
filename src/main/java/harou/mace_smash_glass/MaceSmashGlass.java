package harou.mace_smash_glass;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.item.v1.EnchantmentEvents;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.fabricmc.fabric.api.util.TriState;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.item.ItemGroups;
import net.minecraft.item.Items;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class MaceSmashGlass implements ModInitializer {
	public static final String MOD_ID = "mace-smash-glass";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		LOGGER.info("MaceSmashGlass initialized");

		// Add Mace to Tools item group
		ItemGroupEvents.modifyEntriesEvent(ItemGroups.TOOLS)
			.register((itemGroup) -> itemGroup.addAfter(Items.NETHERITE_HOE, Items.MACE));
		
		// Allow Silk Touch enchantment on Mace using Fabric API
		EnchantmentEvents.ALLOW_ENCHANTING.register((enchantment, target, context) -> {
			if (target.isOf(Items.MACE) && enchantment.matchesKey(Enchantments.SILK_TOUCH)) {
				return TriState.TRUE;
			}
			return TriState.DEFAULT;
		});
	}
}