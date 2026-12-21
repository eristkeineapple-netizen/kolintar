package net.eristkeineapple.kolintar.entity.model;

import net.eristkeineapple.kolintar.KolintarMod;
import net.eristkeineapple.kolintar.entity.custom.GhostEntity;
import net.minecraft.util.Identifier;
import software.bernie.geckolib.model.GeoModel;

public class GhostEntityModel extends GeoModel<GhostEntity> {
	@Override
	public Identifier getModelResource(GhostEntity animatable) {
		return Identifier.of(KolintarMod.MOD_ID, "geo/ghost.geo.json");
	}

	@Override
	public Identifier getTextureResource(GhostEntity animatable) {
		return Identifier.of(KolintarMod.MOD_ID, "textures/entity/ghost.png");
	}

	@Override
	public Identifier getAnimationResource(GhostEntity animatable) {
		return Identifier.of(KolintarMod.MOD_ID, "animations/ghost.animation.json");
	}
}
