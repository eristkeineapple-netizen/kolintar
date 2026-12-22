package net.eristkeineapple.kolintar.item.custom;

import net.eristkeineapple.kolintar.event.HorrorEvents;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.world.World;

public class CursedMusicBoxItem extends Item {
	public CursedMusicBoxItem(Settings settings) {
		super(settings);
	}

	@Override
	public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
		ItemStack stack = user.getStackInHand(hand);
		if (!world.isClient && world instanceof ServerWorld serverWorld) {
			world.playSound(null, user.getBlockPos(), SoundEvents.ENTITY_WITCH_AMBIENT,
					SoundCategory.HOSTILE, 1.0f, 0.6f);
			HorrorEvents.summonGhostNear(serverWorld, user);
		}
		return TypedActionResult.success(stack);
	}
}
