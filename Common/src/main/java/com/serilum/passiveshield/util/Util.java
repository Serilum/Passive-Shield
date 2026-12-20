package com.serilum.passiveshield.util;

import com.natamus.collective.services.Services;
import com.serilum.passiveshield.config.ConfigHandler;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;

public class Util {
	public static InteractionHand getShieldHand(Player player) {
		if (Services.TOOLFUNCTIONS.isShield(player.getOffhandItem())) {
			return InteractionHand.OFF_HAND;
		}
		if (Services.TOOLFUNCTIONS.isShield(player.getMainHandItem())) {
			return InteractionHand.MAIN_HAND;
		}

		return null;
	}

	public static void damageShield(Player player, InteractionHand shieldHand, float incomingDamage) {
		if (incomingDamage < 3.0F) {
			return;
		}

		int durabilityDamage = Mth.ceil(incomingDamage * ConfigHandler.passiveShieldPercentageDamageNegated);
		player.getItemInHand(shieldHand).hurtAndBreak(durabilityDamage, player, LivingEntity.getSlotForHand(shieldHand));
	}
}
