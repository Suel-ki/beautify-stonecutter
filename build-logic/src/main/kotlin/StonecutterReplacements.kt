import dev.kikugie.stonecutter.build.StonecutterBuildExtension

internal fun StonecutterBuildExtension.configureReplacements(ctx: Context) {
	fun isAtLeast(version: String) = eval(ctx.currentMcVersion, ">=$version")

	replacements.string(isAtLeast("1.21.11")) {
		replace("ResourceLocation", "Identifier")
		replace("location()", "identifier()")
	}
	if (ctx.loader.isFabricLike) {
		replacements.string(isAtLeast("26.1.2")) {
			replace("FabricDataOutput", "FabricPackOutput")
		}
	}
	replacements.string(isAtLeast("26.4.1")) {
		replace("SoundEvents.HANGING_ROOTS_BREAK", "SoundEvents.HANGING_ROOTS.breakSound().orElseThrow().value()")
		replace("SoundEvents.AZALEA_LEAVES_BREAK", "SoundEvents.AZALEA_LEAVES.breakSound().orElseThrow().value()")
		replace("SoundEvents.AZALEA_PLACE", "SoundEvents.AZALEA.placeSound().orElseThrow().value()")
		replace("SoundEvents.AMETHYST_CLUSTER_BREAK", "SoundEvents.AMETHYST_CLUSTER.breakSound().orElseThrow().value()")
		replace("SoundEvents.AMETHYST_BLOCK_HIT", "SoundEvents.AMETHYST_BLOCK.hitSound().orElseThrow().value()")
		replace("SoundEvents.CAVE_VINES_PLACE", "SoundEvents.CAVE_VINES.placeSound().orElseThrow().value()")
		replace("getSource(false)", "getSource()")
		replace("net.minecraft.client.renderer.RenderPipelines", "net.minecraft.client.gui.GuiPipeline")
		replace("RenderPipelines.GUI_TEXTURED", "GuiPipeline.TEXTURED")
		if (ctx.loader.isFabricLike) {
			replace(
				"import net.fabricmc.fabric.api.object.builder.v1.world.poi.PoiHelper;",
				"import net.minecraft.world.entity.ai.village.poi.PoiTypes;"
			)
			replace(
				"PoiHelper.register(Beautify.id(name), 1, 1, blocks)",
				"PoiTypes.register(ResourceKey.create(Registries.POINT_OF_INTEREST_TYPE, Beautify.id(name)), ImmutableSet.copyOf(blocks), 1, 1)"
			)
		}
		if (ctx.loader.id == "neoforge") {
			replace("getFlammability", "getBurnOdds")
			replace("getFireSpreadSpeed", "getIgniteOdds")
		}
	}
	replacements.string(isAtLeast("26.4.1")) {
		include("**/MultiFlowerPotBlockEntity.java")
		replace("HolderLookup", "HolderGetter")
	}
}
