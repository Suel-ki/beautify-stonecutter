//? if fabric && >=26.1.2 {
package io.github.suel_ki.beautify.platform.fabric.datagen;

import io.github.suel_ki.beautify.Beautify;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricDynamicRegistryProvider;
import net.minecraft.core.HolderLookup;
//? if <26.3
//import net.minecraft.core.HolderOwner;
import net.minecraft.core.HolderSet;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.trading.TradeCost;
import net.minecraft.world.item.trading.TradeSet;
import net.minecraft.world.item.trading.VillagerTrade;
//? if >=26.3 {
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;
//?} else {
//import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
//?}

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;

public class BeautifyTradeProvider extends FabricDynamicRegistryProvider {

	//? if <26.3 {
	//private static final HolderOwner<VillagerTrade> TRADE_TAG_OWNER = new HolderOwner<>() {
	//	@Override
	//	public boolean canSerializeIn(HolderOwner<VillagerTrade> other) {
	//		return true;
	//	}
	//};
	//?}

	public BeautifyTradeProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
		super(output, registries);
	}

	public static void registerTrades(RegistrySetBuilder builder) {
		builder.add(Registries.VILLAGER_TRADE, context -> {
			for (Trade trade : trades()) {
				context.register(trade.key(), trade.create());
			}
		});
	}

	@Override
	public String getName() {
		return "Beautify villager trades";
	}

	@Override
	protected void configure(HolderLookup.Provider registries, Entries entries) {
		for (Trade trade : trades()) {
			entries.add(trade.key(), trade.create());
		}
		for (int level = 1; level <= 5; level++) {
			tradeSet(entries, registries, level);
		}
	}

	private static List<Trade> trades() {
		List<Trade> trades = new ArrayList<>();
		trades.add(new Trade("1", "emerald_flower_pot", "minecraft:flower_pot", 2, 3, 12, 5));
		trades.add(new Trade("1", "emerald_hanging_pot", "beautify:hanging_pot", 1, 2, 16, 6));
		trades.add(new Trade("1", "emerald_vine", "minecraft:vine", 3, 2, 16, 4));
		trades.add(new Trade("2", "emerald_big_dripleaf", "minecraft:big_dripleaf", 3, 4, 9, 6));
		trades.add(new Trade("2", "emerald_small_dripleaf", "minecraft:small_dripleaf", 4, 3, 8, 6));
		for (String wood : new String[]{"acacia", "bamboo", "birch", "cherry", "crimson", "dark_oak", "jungle", "mangrove", "oak", "pale_oak"
				//? if >=26.3 {
				, "poplar"
				//?}
				, "spruce", "warped"}) {
			trades.add(new Trade("2", "emerald_" + wood + "_trellis", "beautify:" + wood + "_trellis", 2, 1, 16, 6));
		}
		trades.add(new Trade("3", "emerald_lily_pad", "minecraft:lily_pad", 4, 1, 8, 5));
		trades.add(new Trade("3", "emerald_spore_blossom", "minecraft:spore_blossom", 1, 3, 12, 10));
		trades.add(new Trade("4", "emerald_flowering_azalea", "minecraft:flowering_azalea", 1, 2, 16, 7));
		trades.add(new Trade("4", "emerald_moss_block", "minecraft:moss_block", 2, 1, 48, 3));
		trades.add(new Trade("5", "emerald_hanging_roots", "minecraft:hanging_roots", 3, 1, 10, 7));
		trades.add(new Trade("5", "emerald_rooted_dirt", "minecraft:rooted_dirt", 4, 1, 24, 3));
		return trades;
	}

	private static void tradeSet(Entries entries, HolderLookup.Provider registries, int level) {
		TagKey<VillagerTrade> tag = TagKey.create(Registries.VILLAGER_TRADE, Beautify.id("botanist/level_" + level));
		//? if >=26.3 {
		HolderSet.Named<VillagerTrade> trades = registries.lookupOrThrow(Registries.VILLAGER_TRADE).get(tag).orElseThrow();
		//?} else {
		//HolderSet.Named<VillagerTrade> trades = HolderSet.emptyNamed(TRADE_TAG_OWNER, tag);
		//?}
		Optional<Identifier> randomSequence = Optional.of(Beautify.id("trade_set/botanist/level_" + level));
		//? if >=26.3 {
		TradeSet tradeSet = new TradeSet(trades, ContextIntProviders.exactly(2), false, randomSequence);
		//?} else {
		//TradeSet tradeSet = new TradeSet(trades, ConstantValue.exactly(2.0F), false, randomSequence);
		//?}
		entries.add(ResourceKey.create(Registries.TRADE_SET, Beautify.id("botanist/level_" + level)), tradeSet);
	}

	private static Item item(String id) {
		return BuiltInRegistries.ITEM.getValue(Identifier.parse(id));
	}

	private record Trade(String level, String name, String itemId, int givesCount, int wantsCount, int maxUses, int xp) {
		ResourceKey<VillagerTrade> key() {
			return ResourceKey.create(Registries.VILLAGER_TRADE, Beautify.id("botanist/" + level + "/" + name));
		}

		VillagerTrade create() {
			TradeCost wants = new TradeCost(Items.EMERALD, wantsCount);
			ItemStackTemplate gives = new ItemStackTemplate(item(itemId), givesCount);
			//? if >=26.3 {
			return VillagerTrade.builder(wants, gives, maxUses, xp, 0.02F).build();
			//?} else {
			//return new VillagerTrade(wants, gives, maxUses, xp, 0.02F, Optional.empty(), List.of());
			//?}
		}
	}
}
//?}
