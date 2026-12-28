package com.mrbysco.simpleteleporters.client;

import com.mrbysco.simpleteleporters.SimpleTeleporters;
import com.mrbysco.simpleteleporters.config.SimpleTeleportersConfig;
import com.mrbysco.simpleteleporters.integration.GuideMEIntegration;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;

@Mod(value = SimpleTeleporters.MOD_ID, dist = Dist.CLIENT)
public class SimpleTeleportersClient {

	public SimpleTeleportersClient(IEventBus eventBus, ModContainer container) {
		// Register the GuideME guide if GuideME is loaded (client-only, GuideMe references client classes)
		if (SimpleTeleporters.isGuideMELoaded()) {
			GuideMEIntegration.init();
		}

		container.registerConfig(ModConfig.Type.CLIENT, SimpleTeleportersConfig.clientSpec);
		container.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);

		ClientHandler.init(eventBus);
	}
}
