//? if neoforge {
/*package io.github.suel_ki.beautify.platform.neoforge;

import io.github.suel_ki.beautify.Beautify;
import net.minecraft.network.chat.Component;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.repository.Pack;
import net.minecraft.server.packs.repository.PackSource;
import net.neoforged.neoforge.event.AddPackFindersEvent;

public final class BeautifyDataPacks {

	public static void onAddPackFinders(AddPackFindersEvent event) {
		if (event.getPackType() != PackType.SERVER_DATA) {
			return;
		}
		event.addPackFinders(
				Beautify.id("datapacks/beautify_no_advancements"),
				PackType.SERVER_DATA,
				Component.literal("Disable Beautify Advancements"),
				PackSource.FEATURE,
				false,
				Pack.Position.TOP);
	}
}
*///?}
