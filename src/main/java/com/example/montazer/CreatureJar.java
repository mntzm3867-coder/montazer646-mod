package com.example.montazer;

import net.fabricmc.api.ModInitializer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;

public class CreatureJar implements ModInitializer {

	public static final String MOD_ID = "montazer";

	public static class CreatureJarBlock extends Block {
		public CreatureJarBlock(BlockBehaviour.Properties properties) { super(properties); }
		@Override
		protected com.mojang.serialization.MapCodec<? extends Block> codec() {
			return simpleCodec(CreatureJarBlock::new);
		}

		@Override
		protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos,
				Player player, BlockHitResult hit) {
			if (!level.isClientSide) {
				EntityType.byString("minecraft:bat").ifPresent(t -> { var e = t.create(level); if (e != null) { e.moveTo(pos, 0.0F, 0.0F); level.addFreshEntity(e); } });
				level.setBlock(pos, net.minecraft.world.level.block.Blocks.AIR.defaultBlockState(), 2);
			}
			return InteractionResult.SUCCESS;
		}
	}

	public static Block CREATUREJAR_BLOCK;
	public static Item CREATUREJAR_ITEM;
	@Override
	public void onInitialize() {
		CREATUREJAR_BLOCK = Registry.register(BuiltInRegistries.BLOCK, id("creature_jar"),
				new CreatureJarBlock(BlockBehaviour.Properties.of().strength(0.5F, 1.0F).sound(net.minecraft.world.level.block.SoundType.WOOD)));
		CREATUREJAR_ITEM = Registry.register(BuiltInRegistries.ITEM, id("creature_jar"), new BlockItem(CREATUREJAR_BLOCK, new Item.Properties()));
		ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.FUNCTIONAL_BLOCKS)
				.register(entries -> entries.accept(CREATUREJAR_ITEM));
	}

	public static ResourceLocation id(String path) {
		return ResourceLocation.fromNamespaceAndPath(MOD_ID, path);
	}
}
