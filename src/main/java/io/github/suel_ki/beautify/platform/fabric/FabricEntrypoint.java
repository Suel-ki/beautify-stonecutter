//? if fabric {
package io.github.suel_ki.beautify.platform.fabric;

import io.github.suel_ki.beautify.Beautify;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.network.chat.Component;
//? if >=1.21.11 {
import net.fabricmc.fabric.api.resource.v1.pack.PackActivationType;
import net.fabricmc.fabric.impl.resource.ResourceLoaderImpl;
//?} else {
//import net.fabricmc.fabric.api.resource.ResourcePackActivationType;
//import net.fabricmc.fabric.impl.resource.loader.ResourceManagerHelperImpl;
//?}

public class FabricEntrypoint implements ModInitializer {

	@Override
	public void onInitialize() {
		new Beautify().onInitialize();
		registerDataPacks();
	}

	private static void registerDataPacks() {
		//? if >=1.21.11 {
		ResourceLoaderImpl.registerBuiltinPack(
				Beautify.id("beautify_no_advancements"),
				"datapacks/beautify_no_advancements",
				FabricLoader.getInstance().getModContainer(Beautify.MODID).orElseThrow(),
				Component.literal("Disable Beautify Advancements"),
				PackActivationType.NORMAL);
		//?} else {
		//ResourceManagerHelperImpl.registerBuiltinResourcePack(
		//		Beautify.id("beautify_no_advancements"),
		//		"datapacks/beautify_no_advancements",
		//		FabricLoader.getInstance().getModContainer(Beautify.MODID).orElseThrow(),
		//		Component.literal("Disable Beautify Advancements"),
		//		ResourcePackActivationType.NORMAL);
		//?}
	}
}
//?}
