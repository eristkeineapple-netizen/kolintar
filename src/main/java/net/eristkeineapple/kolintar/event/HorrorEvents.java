package net.eristkeineapple.kolintar.event;

import net.eristkeineapple.kolintar.effect.ModEffects;
import net.eristkeineapple.kolintar.entity.ModEntities;
import net.eristkeineapple.kolintar.entity.custom.GhostEntity;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.entity.SpawnLocationTypes;
import net.minecraft.entity.SpawnRestriction;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.registry.Registries;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.world.Heightmap;
import net.minecraft.world.LightType;

import java.util.Random;

public class HorrorEvents {
	private static final Random RANDOM = new Random();
	private static final int SCARE_INTERVAL_TICKS = 200;

	private static final SoundEvent[] SCARE_SOUNDS = {
			SoundEvents.ENTITY_WITHER_SPAWN,
			SoundEvents.ENTITY_GHAST_SCREAM,
			SoundEvents.ENTITY_ENDER_DRAGON_GROWL,
			SoundEvents.ENTITY_WITHER_AMBIENT
	};

	private static int tickCounter = 0;

	public static void register() {
		ServerTickEvents.END_SERVER_TICK.register(HorrorEvents::onServerTick);

		SpawnRestriction.register(ModEntities.GHOST,
				SpawnLocationTypes.ON_GROUND,
				Heightmap.Type.MOTION_BLOCKING_NO_LEAVES,
				HostileEntity::canSpawnInDark);
		SpawnRestriction.register(ModEntities.DEMON,
				SpawnLocationTypes.ON_GROUND,
				Heightmap.Type.MOTION_BLOCKING_NO_LEAVES,
				HostileEntity::canSpawnInDark);

		BiomeModifications.addSpawn(BiomeSelectors.all(), SpawnGroup.MONSTER,
				ModEntities.GHOST, 8, 1, 2);
		BiomeModifications.addSpawn(BiomeSelectors.all(), SpawnGroup.MONSTER,
				ModEntities.DEMON, 2, 1, 1);
	}

	private static void onServerTick(MinecraftServer server) {
		if (++tickCounter % SCARE_INTERVAL_TICKS != 0) {
			return;
		}
		for (ServerPlayerEntity player : server.getPlayerManager().getPlayerList()) {
			ServerWorld world = player.getServerWorld();
			boolean dark = world.getLightLevel(LightType.BLOCK, player.getBlockPos()) <= 4;
			if ((!world.isDay() || dark) && RANDOM.nextFloat() < 0.3f) {
				jumpscare(world, player);
			}
		}
	}

	private static void jumpscare(ServerWorld world, ServerPlayerEntity player) {
		playScareSound(world, player);
		spawnScareParticles(world, player);
		player.addStatusEffect(new StatusEffectInstance(
				Registries.STATUS_EFFECT.entryOf(ModEffects.DREAD_KEY), 200, 0, false, true, true));

		if (RANDOM.nextFloat() < 0.4f) {
			summonGhostNear(world, player);
		}
	}

	private static void playScareSound(ServerWorld world, PlayerEntity player) {
		SoundEvent sound = SCARE_SOUNDS[RANDOM.nextInt(SCARE_SOUNDS.length)];
		world.playSound(null, player.getBlockPos(), sound,
				SoundCategory.HOSTILE, 1.0f, 0.5f + RANDOM.nextFloat() * 0.3f);
	}

	private static void spawnScareParticles(ServerWorld world, PlayerEntity player) {
		double x = player.getX();
		double y = player.getY() + 1.0;
		double z = player.getZ();
		world.spawnParticles(ParticleTypes.SCULK_SOUL, x, y, z, 12, 0.6, 0.8, 0.6, 0.02);
		world.spawnParticles(ParticleTypes.WHITE_ASH, x, y, z, 8, 0.8, 1.0, 0.8, 0.01);
	}

	public static void summonGhostNear(ServerWorld world, PlayerEntity player) {
		double angle = RANDOM.nextDouble() * Math.PI * 2;
		double distance = 4 + RANDOM.nextDouble() * 4;
		double x = player.getX() + Math.cos(angle) * distance;
		double y = player.getY();
		double z = player.getZ() + Math.sin(angle) * distance;

		GhostEntity ghost = ModEntities.GHOST.create(world);
		if (ghost != null) {
			ghost.setPosition(x, y, z);
			ghost.setTarget(player);
			world.spawnEntity(ghost);
			world.spawnParticles(ParticleTypes.SCULK_SOUL, x, y + 1, z, 20, 0.5, 1.0, 0.5, 0.05);
		}
	}
}
