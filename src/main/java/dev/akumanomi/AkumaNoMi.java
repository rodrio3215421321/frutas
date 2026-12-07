package dev.akumanomi;

import dev.akumanomi.data.ModAttachments;
import dev.akumanomi.fruit.DevilFruits;
import dev.akumanomi.item.ModItems;
import net.fabricmc.api.ModInitializer;
import net.minecraft.resources.Identifier;

public class AkumaNoMi implements ModInitializer {
    public static final String MOD_ID = "akumanomi";

    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(MOD_ID, path);
    }

    @Override
    public void onInitialize() {
        DevilFruits.bootstrap();
        ModAttachments.register();
        ModItems.register();
    }
}
