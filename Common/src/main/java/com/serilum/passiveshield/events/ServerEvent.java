package com.serilum.passiveshield.events;

import com.serilum.passiveshield.config.ConfigHandler;
import com.serilum.passiveshield.util.Util;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

public class ServerEvent {
	public static float onEntityDamageTaken(Level level, Entity entity, DamageSource damageSource, float damageAmount) {
		float reducedDamage = onEntityIncomingDamage(level, entity, damageSource, damageAmount);
		onEntityDamageApplied(level, entity, damageSource, damageAmount);
		return reducedDamage;
	}

	public static float onEntityIncomingDamage(Level level, Entity entity, DamageSource damageSource, float damageAmount) {
		if (level.isClientSide()) {
			return damageAmount;
		}

		if (entity instanceof Player) {
			Player player = (Player)entity;
			if (Util.getShieldHand(player) == null) {
				return damageAmount;
			}

			double modifier = 1.0 -ConfigHandler.passiveShieldPercentageDamageNegated;
			return (float)(damageAmount*modifier);
		}

		return damageAmount;
	}

	public static void onEntityDamageApplied(Level level, Entity entity, DamageSource damageSource, float damageAmount) {
		if (level.isClientSide() || !ConfigHandler.passiveShieldTakesDurabilityDamage) {
			return;
		}

		if (!(entity instanceof Player player)) {
			return;
		}

		if (player.isBlocking() || damageSource.is(DamageTypeTags.BYPASSES_SHIELD)) {
			return;
		}

		InteractionHand shieldHand = Util.getShieldHand(player);
		if (shieldHand == null) {
			return;
		}

		Util.damageShield(player, shieldHand, damageAmount);
	}
}
