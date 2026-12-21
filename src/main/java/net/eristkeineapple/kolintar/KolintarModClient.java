package net.eristkeineapple.kolintar;

import net.eristkeineapple.kolintar.entity.ModEntities;
import net.eristkeineapple.kolintar.entity.renderer.DemonEntityRenderer;
import net.eristkeineapple.kolintar.entity.renderer.GhostEntityRenderer;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;

public class KolintarModClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		EntityRendererRegistry.register(ModEntities.GHOST, GhostEntityRenderer::new);
		EntityRendererRegistry.register(ModEntities.DEMON, DemonEntityRenderer::new);
	}
}
