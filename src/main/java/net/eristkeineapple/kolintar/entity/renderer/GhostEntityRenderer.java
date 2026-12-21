package net.eristkeineapple.kolintar.entity.renderer;

import net.eristkeineapple.kolintar.entity.custom.GhostEntity;
import net.eristkeineapple.kolintar.entity.model.GhostEntityModel;
import net.minecraft.client.render.entity.EntityRendererFactory;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class GhostEntityRenderer extends GeoEntityRenderer<GhostEntity> {
	public GhostEntityRenderer(EntityRendererFactory.Context context) {
		super(context, new GhostEntityModel());
		this.shadowRadius = 0.6f;
	}
}
