package dev.akumanomi.fruit;

import dev.akumanomi.AkumaNoMi;
import net.minecraft.resources.Identifier;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;

public final class DevilFruits {
    private static final Map<Identifier, DevilFruit> REGISTRY = new LinkedHashMap<>();

    public static final DevilFruit MERA_MERA = register("mera_mera_no_mi");
    public static final DevilFruit GOMU_GOMU = register("gomu_gomu_no_mi");
    public static final DevilFruit HIE_HIE   = register("hie_hie_no_mi");
    public static final DevilFruit GORO_GORO = register("goro_goro_no_mi");
    public static final DevilFruit OPE_OPE   = register("ope_ope_no_mi");

    private static DevilFruit register(String name) {
        DevilFruit fruit = new DevilFruit(AkumaNoMi.id(name));
        REGISTRY.put(fruit.id(), fruit);
        return fruit;
    }

    public static DevilFruit get(Identifier id) { return REGISTRY.get(id); }
    public static Collection<DevilFruit> all() { return REGISTRY.values(); }

    /** Fuerza la carga de la clase (y por tanto el registro de las frutas). */
    public static void bootstrap() {}
}
