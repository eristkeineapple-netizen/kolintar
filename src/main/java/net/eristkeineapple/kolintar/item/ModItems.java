package net.eristkeineapple.kolintar.item;

import net.eristkeineapple.kolintar.KolintarMod;
import net.eristkeineapple.kolintar.item.custom.CursedMusicBoxItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModItems {
	public static final Item CURSED_MUSIC_BOX = Registry.register(
			Registries.ITEM,
			Identifier.of(KolintarMod.MOD_ID, "cursed_music_box"),
			new CursedMusicBoxItem(new Item.Settings().maxCount(1))
	);

	public static void register() {
		KolintarMod.LOGGER.info("Registering Kolintar items");
	}
}
