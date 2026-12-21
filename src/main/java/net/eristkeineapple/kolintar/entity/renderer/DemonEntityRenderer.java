package net.eristkeineapple.kolintar.entity.renderer;

import net.eristkeineapple.kolintar.entity.custom.DemonEntity;
import net.eristkeineapple.kolintar.entity.model.DemonEntityModel;
import net.minecraft.client.render.entity.EntityRendererFactory;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class DemonEntityRenderer extends GeoEntityRenderer<DemonEntity> {
	public DemonEntityRenderer(EntityRendererFactory.Context context) {
		super(context, new DemonEntityModel());
		this.shadowRadius = 0.8f;
	}
}
