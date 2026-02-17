/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.guidebooktutorial.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredItem;

import net.minecraft.world.item.Item;

import net.mcreator.guidebooktutorial.item.UhhhItem;
import net.mcreator.guidebooktutorial.GuidebooktutorialMod;

public class GuidebooktutorialModItems {
	public static final DeferredRegister.Items REGISTRY = DeferredRegister.createItems(GuidebooktutorialMod.MODID);
	public static final DeferredItem<Item> UHHH = REGISTRY.register("uhhh", UhhhItem::new);
	// Start of user code block custom items
	// End of user code block custom items
}