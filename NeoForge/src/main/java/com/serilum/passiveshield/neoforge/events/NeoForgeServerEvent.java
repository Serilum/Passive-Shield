package com.serilum.passiveshield.neoforge.events;

import com.serilum.passiveshield.events.ServerEvent;
import net.minecraft.world.entity.Entity;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.entity.living.LivingDamageEvent;
import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;

public class NeoForgeServerEvent {
	@SubscribeEvent
	public static void onEntityDamageTaken(LivingIncomingDamageEvent e) {
		Entity entity = e.getEntity();

		float damageAmount = e.getAmount();
		float newAmount = ServerEvent.onEntityIncomingDamage(entity.level(), entity, e.getSource(), damageAmount);

		if (newAmount != damageAmount) {
			e.setAmount(newAmount);
		}
	}

	@SubscribeEvent
	public static void onEntityDamageApplied(LivingDamageEvent.Pre e) {
		Entity entity = e.getEntity();
		ServerEvent.onEntityDamageApplied(entity.level(), entity, e.getSource(), e.getOriginalDamage());
	}
}
