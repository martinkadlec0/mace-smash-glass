package harou.mace_smash_glass.mixin;

import java.util.List;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;

import net.fabricmc.fabric.api.tag.convention.v2.ConventionalBlockTags;
import net.minecraft.block.Block;
import net.minecraft.component.type.ToolComponent;
import net.minecraft.item.MaceItem;
import net.minecraft.registry.Registries;
import net.minecraft.registry.RegistryEntryLookup;


@Mixin(MaceItem.class)
public class MaceItemMixin {
	/**
	 * @author MaceSmashGlass
	 * @reason Allow mace to mine in creative mode by setting the last parameter to true and reduces
	 * the damage taken from break block from 2 to 1.
	 */
	@Overwrite
	public static ToolComponent createToolComponent() {
		RegistryEntryLookup<Block> lv = Registries.createEntryLookup(Registries.BLOCK);
		return new ToolComponent(List.of(
			ToolComponent.Rule.of(lv.getOrThrow(ConventionalBlockTags.GLASS_BLOCKS), 20.0f),
			ToolComponent.Rule.of(lv.getOrThrow(ConventionalBlockTags.GLASS_PANES), 20.0f)
		), 1.0f, 1, true);
	}
}