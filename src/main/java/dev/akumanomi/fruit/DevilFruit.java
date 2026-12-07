package dev.akumanomi.fruit;

import net.minecraft.resources.Identifier;

public record DevilFruit(Identifier id) {
    public String translationKey() {
        return "fruit." + id.getNamespace() + "." + id.getPath();
    }
}
