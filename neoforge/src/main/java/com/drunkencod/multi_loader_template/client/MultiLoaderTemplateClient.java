package com.drunkencod.multi_loader_template.client;

import com.drunkencod.multi_loader_template.Constants;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;

@Mod(value = Constants.MOD_ID, dist = Dist.CLIENT)
public class MultiLoaderTemplateClient {

    public MultiLoaderTemplateClient(ModContainer container) {
        // enables the "Config" button in the "Mods" menu:
        container.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);
    }
}
