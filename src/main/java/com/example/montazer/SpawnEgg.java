package com.example.montazer;

import net.fabricmc.api.ModInitializer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;

public class SpawnEgg implements ModInitializer {

	public static final String MOD_ID = "montazer";

	public static final int HATCH_TICKS = 600;
	public static final int HATCH_COUNT = 1;
	public static Block EGG;
	public static Item EGG_ITEM;

	public static class EggBlock extends Block {
		public EggBlock(BlockBehaviour.Properties properties) {
			super(properties);
		}

		@Override
		protected void onPlace(BlockState state, Level level, BlockPos pos, BlockState oldState, boolean moved) {
			super.onPlace(state, level, pos, oldState, moved);
			if (!level.isClientSide) level.scheduleTick(pos, this, HATCH_TICKS);
		}

		@Override
		protected void tick(BlockState state, ServerLevel level, BlockPos pos, net.minecraft.util.RandomSource random) {
			super.tick(state, level, pos, random);
			for (int i = 0; i < HATCH_COUNT; i++) {
			EntityType.byString("minecraft:wolf").ifPresent(t -> {
				var spawned = t.create(level);
				if (spawned != null) {
					spawned.moveTo(pos, 0.0F, 0.0F);
					level.addFreshEntity(spawned);
				}
			});
			}
			level.levelEvent(1032, pos, 0);
			level.removeBlock(pos, false);
		}
	}

	@Override
	public void onInitialize() {
		EGG = Registry.register(BuiltInRegistries.BLOCK, id("spawn_egg"),
				new EggBlock(BlockBehaviour.Properties.of().strength(0.8F).sound(net.minecraft.world.level.block.SoundType.STONE)));
		EGG_ITEM = Registry.register(BuiltInRegistries.ITEM, id("spawn_egg"), new BlockItem(EGG, new Item.Properties()));
		ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.NATURAL_BLOCKS)
				.register(entries -> entries.accept(EGG_ITEM));
	}

	public static ResourceLocation id(String path) {
		return ResourceLocation.fromNamespaceAndPath(MOD_ID, path);
	}
}
