package com.example.montazer.client;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import com.example.montazer.MyCarEntity;

public class MyCarRenderer extends MobRenderer<MyCarEntity, MyCarModel> {

	private static final ResourceLocation TEX = ResourceLocation.fromNamespaceAndPath("montazer", "textures/entity/my_car.png");

	public MyCarRenderer(EntityRendererProvider.Context ctx) {
		super(ctx, new MyCarModel(ctx.bakeLayer(MyCarClient.LAYER)), 0.5F);
	}

	@Override
	public ResourceLocation getTextureLocation(MyCarEntity entity) {
		return TEX;
	}
}
