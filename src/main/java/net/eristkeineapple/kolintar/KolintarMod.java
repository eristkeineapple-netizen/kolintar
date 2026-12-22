package net.eristkeineapple.kolintar;

import net.eristkeineapple.kolintar.effect.ModEffects;
import net.eristkeineapple.kolintar.entity.ModEntities;
import net.eristkeineapple.kolintar.entity.custom.DemonEntity;
import net.eristkeineapple.kolintar.entity.custom.GhostEntity;
import net.eristkeineapple.kolintar.event.HorrorEvents;
import net.eristkeineapple.kolintar.item.ModItems;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class KolintarMod implements ModInitializer {
	public static final String MOD_ID = "kolintar";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		ModEntities.register();
		ModItems.register();
		ModEffects.register();

		FabricDefaultAttributeRegistry.register(ModEntities.GHOST, GhostEntity.createGhostAttributes());
		FabricDefaultAttributeRegistry.register(ModEntities.DEMON, DemonEntity.createDemonAttributes());

		HorrorEvents.register();

		LOGGER.info("Kolintar horror mod initialized!");
	}
}
