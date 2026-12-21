package io.github.suel_ki.beautify.util;

import io.github.suel_ki.beautify.core.init.SoundInit;
//? if >=26.4.1 {
//import net.minecraft.resources.ResourceKey;
//import net.minecraft.world.level.block.sounds.BlockSoundSet;
//import net.minecraft.world.level.block.sounds.BlockSoundSets;
//?} else {
import net.minecraft.world.level.block.SoundType;
//?}

public final class BlockSound {
	//? if >=26.4.1 {
	/*private final ResourceKey<BlockSoundSet> key;

	private BlockSound(ResourceKey<BlockSoundSet> key) {
		this.key = key;
	}

	public ResourceKey<BlockSoundSet> vanilla() {
		return key;
	}

	public static final BlockSound BOOKSTACK = new BlockSound(SoundInit.BOOKSTACK_SOUNDS);
	public static final BlockSound WOOD = new BlockSound(BlockSoundSets.WOOD);
	public static final BlockSound STONE = new BlockSound(BlockSoundSets.STONE);
	public static final BlockSound WOOL = new BlockSound(BlockSoundSets.WOOL);
	public static final BlockSound GLASS = new BlockSound(BlockSoundSets.GLASS);
	public static final BlockSound LANTERN = new BlockSound(BlockSoundSets.LANTERN);
	public static final BlockSound SCAFFOLDING = new BlockSound(BlockSoundSets.SCAFFOLDING);
	public static final BlockSound CHAIN = new BlockSound(BlockSoundSets.CHAIN);
	public static final BlockSound BAMBOO = new BlockSound(BlockSoundSets.BAMBOO);
	*///?} else {
	private final SoundType type;

	private BlockSound(SoundType type) {
		this.type = type;
	}

	public SoundType vanilla() {
		return type;
	}

	public static final BlockSound BOOKSTACK = new BlockSound(SoundInit.BOOKSTACK_SOUNDS);
	public static final BlockSound WOOD = new BlockSound(SoundType.WOOD);
	public static final BlockSound STONE = new BlockSound(SoundType.STONE);
	public static final BlockSound WOOL = new BlockSound(SoundType.WOOL);
	public static final BlockSound GLASS = new BlockSound(SoundType.GLASS);
	public static final BlockSound LANTERN = new BlockSound(SoundType.LANTERN);
	public static final BlockSound SCAFFOLDING = new BlockSound(SoundType.SCAFFOLDING);
	public static final BlockSound CHAIN = new BlockSound(SoundType.CHAIN);
	public static final BlockSound BAMBOO = new BlockSound(SoundType.BAMBOO);
	//?}
}
