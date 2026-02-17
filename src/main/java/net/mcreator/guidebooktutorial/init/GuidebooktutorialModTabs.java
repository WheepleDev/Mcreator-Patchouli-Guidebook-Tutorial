/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.guidebooktutorial.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;

import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.network.chat.Component;
import net.minecraft.core.registries.Registries;

import net.mcreator.guidebooktutorial.GuidebooktutorialMod;

public class GuidebooktutorialModTabs {
	public static final DeferredRegister<CreativeModeTab> REGISTRY = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, GuidebooktutorialMod.MODID);
	public static final DeferredHolder<CreativeModeTab, CreativeModeTab> IDK = REGISTRY.register("idk",
			() -> CreativeModeTab.builder().title(Component.translatable("item_group.guidebooktutorial.idk")).icon(() -> new ItemStack(Blocks.BIRCH_WOOD)).displayItems((parameters, tabData) -> {
				tabData.accept(GuidebooktutorialModItems.UHHH.get());
			}).withSearchBar().build());
}