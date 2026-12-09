package com.axialeaa.florumsporum;

import com.axialeaa.florumsporum.registry.ModAttachmentTypes;
import com.axialeaa.florumsporum.registry.ModGameRules;
import com.axialeaa.florumsporum.registry.ModSoundEvents;
import net.fabricmc.api.ModInitializer;
import net.minecraft.resources.Identifier;

public class FlorumSporum implements ModInitializer {

    public static final String MOD_ID = "florum-sporum";

    @Override
    public void onInitialize() {
		ModAttachmentTypes.init();
		ModGameRules.init();
		ModSoundEvents.init();
    }

    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(MOD_ID, path);
    }

}
