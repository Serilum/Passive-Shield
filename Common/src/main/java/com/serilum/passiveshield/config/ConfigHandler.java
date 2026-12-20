package com.serilum.passiveshield.config;

import com.serilum.collective.config.DuskConfig;
import com.serilum.passiveshield.util.Reference;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class ConfigHandler extends DuskConfig {
	public static HashMap<String, List<String>> configMetaData = new HashMap<String, List<String>>();

	@Entry public static boolean hideShieldWhenNotInUse = true;
	@Entry(min = 0.0, max = 1.0) public static double passiveShieldPercentageDamageNegated = 0.3333;
	@Entry public static boolean passiveShieldTakesDurabilityDamage = true;

	public static void initConfig() {
		configMetaData.put("hideShieldWhenNotInUse", Arrays.asList(
			"When enabled, the shield will be hidden unless a player presses right-click."
		));
		configMetaData.put("passiveShieldPercentageDamageNegated", Arrays.asList(
			"The percentage of damage that will be negated when a player is hit while holding a shield that's not held high."
		));
		configMetaData.put("passiveShieldTakesDurabilityDamage", Arrays.asList(
			"Whether the shield loses durability for the damage it negates, from hits of 3 damage or more."
		));

		DuskConfig.init(Reference.NAME, Reference.MOD_ID, ConfigHandler.class);
	}
}