package net.eristkeineapple.kolintar.entity.model;

import net.eristkeineapple.kolintar.KolintarMod;
import net.eristkeineapple.kolintar.entity.custom.DemonEntity;
import net.minecraft.util.Identifier;
import software.bernie.geckolib.model.GeoModel;

public class DemonEntityModel extends GeoModel<DemonEntity> {
	@Override
	public Identifier getModelResource(DemonEntity animatable) {
		return Identifier.of(KolintarMod.MOD_ID, "geo/demon.geo.json");
	}

	@Override
	public Identifier getTextureResource(DemonEntity animatable) {
		return Identifier.of(KolintarMod.MOD_ID, "textures/entity/demon.png");
	}

	@Override
	public Identifier getAnimationResource(DemonEntity animatable) {
		return Identifier.of(KolintarMod.MOD_ID, "animations/demon.animation.json");
	}
}
