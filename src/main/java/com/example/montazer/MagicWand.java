package com.example.montazer;

import net.fabricmc.api.ModInitializer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.level.Level;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;

public class MagicWand implements ModInitializer {

	public static final String MOD_ID = "montazer";

	public static Item WAND;

	public static class WandItem extends Item {
		public WandItem(Properties properties) {
			super(properties);
		}

		@Override
		public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
			if (level.isClientSide) return InteractionResultHolder.consume(stack0());
			ItemStack stack = player.getItemInHand(hand);
		var hitAt = BlockPos.containing(player.pick(64.0D, 1.0F, false).getLocation());
		var near = level.getEntitiesOfClass(net.minecraft.world.entity.LivingEntity.class, player.getBoundingBox().inflate(10.0D));
		for (var t : near) {
			if (t == player || !(t instanceof net.minecraft.world.entity.monster.Monster)) continue;
			t.hurt(player.damageSources().magic(), 6.0F);
			t.igniteForSeconds(8);
		}
		for (BlockPos p2 : BlockPos.betweenClosed(hitAt.offset(-5, -2, -5), hitAt.offset(5, 2, 5))) {
			if (!level.getBlockState(p2).isAir() && level.getBlockState(p2).getBlock() != net.minecraft.world.level.block.Blocks.BEDROCK) level.destroyBlock(p2, false, player);
		}
		level.playSound(null, hitAt, net.minecraft.sounds.SoundEvents.LIGHTNING_BOLT_THUNDER, net.minecraft.sounds.SoundSource.PLAYERS, 1.2F, 0.6F);
			player.getCooldowns().addCooldown(this, 100);
			stack.hurtAndBreak(1, player, net.minecraft.world.entity.EquipmentSlot.MAINHAND);
			player.sendSystemMessage(net.minecraft.network.chat.Component.literal("العصا استُعملت — تبريد قصير بدأ"));
			return InteractionResultHolder.consume(stack);
		}
	}

	private static ItemStack stack0() { return ItemStack.EMPTY; }

	@Override
	public void onInitialize() {
		WAND = Registry.register(BuiltInRegistries.ITEM, id("magic_wand"), new WandItem(new Item.Properties().stacksTo(1).durability(120)));
		ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.TOOLS_AND_UTILITIES)
				.register(entries -> entries.accept(WAND));
	}

	public static ResourceLocation id(String path) {
		return ResourceLocation.fromNamespaceAndPath(MOD_ID, path);
	}
}
