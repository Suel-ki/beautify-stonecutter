//? if fabric && >=26.1.2 {
package io.github.suel_ki.beautify.platform.fabric.datagen;

import io.github.suel_ki.beautify.Beautify;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.trading.VillagerTrade;

import java.util.concurrent.CompletableFuture;

public class BeautifyVillagerTradeTagProvider extends FabricTagsProvider<VillagerTrade> {

	private static final String[][] TRADE_NAMES = {
			{"emerald_flower_pot", "emerald_hanging_pot", "emerald_vine"},
			{"emerald_acacia_trellis", "emerald_bamboo_trellis", "emerald_big_dripleaf", "emerald_birch_trellis",
					"emerald_cherry_trellis", "emerald_crimson_trellis", "emerald_dark_oak_trellis",
					"emerald_jungle_trellis", "emerald_mangrove_trellis", "emerald_oak_trellis",
					"emerald_pale_oak_trellis",
					//? if >=26.3 {
					"emerald_poplar_trellis",
					//?}
					"emerald_small_dripleaf", "emerald_spruce_trellis", "emerald_warped_trellis"},
			{"emerald_lily_pad", "emerald_spore_blossom"},
			{"emerald_flowering_azalea", "emerald_moss_block"},
			{"emerald_hanging_roots", "emerald_rooted_dirt"}
	};

	public BeautifyVillagerTradeTagProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
		super(output, Registries.VILLAGER_TRADE, registries);
	}

	@Override
	protected void addTags(HolderLookup.Provider provider) {
		for (int level = 1; level <= TRADE_NAMES.length; level++) {
			var tag = builder(TagKey.create(Registries.VILLAGER_TRADE, Beautify.id("botanist/level_" + level)));
			for (String name : TRADE_NAMES[level - 1]) {
				tag.add(ResourceKey.create(Registries.VILLAGER_TRADE, Beautify.id("botanist/" + level + "/" + name)));
			}
		}
	}
}
//?}
