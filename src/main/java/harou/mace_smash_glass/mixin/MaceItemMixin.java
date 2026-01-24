package harou.mace_smash_glass.mixin;

import java.util.List;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;

import net.fabricmc.fabric.api.tag.convention.v2.ConventionalBlockTags;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.MaceItem;
import net.minecraft.world.item.component.Tool;
import net.minecraft.world.level.block.Block;


@Mixin(MaceItem.class)
public class MaceItemMixin {
	/**
	 * @author MaceSmashGlass
	 * @reason Allow mace to mine in creative mode by setting the last parameter to true and reduces
	 * the damage taken from break block from 2 to 1.
	 */
	@Overwrite
	public static Tool createToolProperties() {
		HolderGetter<Block> lv = BuiltInRegistries.acquireBootstrapRegistrationLookup(BuiltInRegistries.BLOCK);
		return new Tool(List.of(
			Tool.Rule.overrideSpeed(lv.getOrThrow(ConventionalBlockTags.GLASS_BLOCKS), 20.0f),
			Tool.Rule.overrideSpeed(lv.getOrThrow(ConventionalBlockTags.GLASS_PANES), 20.0f)
		), 1.0f, 1, true);
	}
}