package net.eristkeineapple.kolintar.entity;

import net.eristkeineapple.kolintar.KolintarMod;
import net.eristkeineapple.kolintar.entity.custom.DemonEntity;
import net.eristkeineapple.kolintar.entity.custom.GhostEntity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModEntities {
	public static final EntityType<GhostEntity> GHOST = Registry.register(
			Registries.ENTITY_TYPE,
			Identifier.of(KolintarMod.MOD_ID, "ghost"),
			EntityType.Builder.<GhostEntity>create(GhostEntity::new, SpawnGroup.MONSTER)
					.dimensions(0.9f, 2.2f)
					.build("kolintar:ghost")
	);

	public static final EntityType<DemonEntity> DEMON = Registry.register(
			Registries.ENTITY_TYPE,
			Identifier.of(KolintarMod.MOD_ID, "demon"),
			EntityType.Builder.<DemonEntity>create(DemonEntity::new, SpawnGroup.MONSTER)
					.dimensions(1.2f, 2.8f)
					.build("kolintar:demon")
	);

	public static void register() {
		KolintarMod.LOGGER.info("Registering Kolintar entities");
	}
}
