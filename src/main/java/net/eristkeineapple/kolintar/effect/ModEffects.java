package net.eristkeineapple.kolintar.effect;

import net.eristkeineapple.kolintar.KolintarMod;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectCategory;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.util.Identifier;

public class ModEffects {
	public static final RegistryKey<StatusEffect> DREAD_KEY = RegistryKey.of(
			Registries.STATUS_EFFECT.getKey(),
			Identifier.of(KolintarMod.MOD_ID, "dread")
	);

	public static final StatusEffect DREAD = Registry.register(
			Registries.STATUS_EFFECT,
			DREAD_KEY.getValue(),
			new StatusEffect(StatusEffectCategory.HARMFUL, 0x1A0A2E) {
			}
	);

	public static void register() {
		KolintarMod.LOGGER.info("Registering Kolintar effects");
	}
}
