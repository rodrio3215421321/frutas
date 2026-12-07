package dev.akumanomi.data;

import dev.akumanomi.AkumaNoMi;
import dev.akumanomi.fruit.DevilFruit;
import dev.akumanomi.fruit.DevilFruits;
import net.fabricmc.fabric.api.attachment.v1.AttachmentRegistry;
import net.fabricmc.fabric.api.attachment.v1.AttachmentSyncPredicate;
import net.fabricmc.fabric.api.attachment.v1.AttachmentType;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Player;
import org.jspecify.annotations.Nullable;

public final class ModAttachments {
    public static final AttachmentType<Identifier> DEVIL_FRUIT = AttachmentRegistry.create(
            AkumaNoMi.id("devil_fruit"),
            builder -> builder
                    .persistent(Identifier.CODEC)
                    .copyOnDeath()
                    .syncWith(Identifier.STREAM_CODEC, AttachmentSyncPredicate.targetOnly())
    );

    public static @Nullable DevilFruit getFruit(Player player) {
        Identifier id = player.getAttached(DEVIL_FRUIT);
        return id == null ? null : DevilFruits.get(id);
    }

    public static boolean hasFruit(Player player) {
        return getFruit(player) != null;
    }

    /** Solo llamar desde el servidor. */
    public static void setFruit(Player player, DevilFruit fruit) {
        player.setAttached(DEVIL_FRUIT, fruit.id());
    }

    public static void register() {}
}
