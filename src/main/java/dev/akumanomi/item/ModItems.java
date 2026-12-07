package dev.akumanomi.item;

import dev.akumanomi.fruit.DevilFruit;
import dev.akumanomi.fruit.DevilFruits;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;

import java.util.LinkedHashMap;
import java.util.Map;

public final class ModItems {
    private static final Map<DevilFruit, Item> FRUIT_ITEMS = new LinkedHashMap<>();

    public static final Item MERA_MERA_NO_MI = registerFruit(DevilFruits.MERA_MERA);
    public static final Item GOMU_GOMU_NO_MI = registerFruit(DevilFruits.GOMU_GOMU);
    public static final Item HIE_HIE_NO_MI   = registerFruit(DevilFruits.HIE_HIE);
    public static final Item GORO_GORO_NO_MI = registerFruit(DevilFruits.GORO_GORO);
    public static final Item OPE_OPE_NO_MI   = registerFruit(DevilFruits.OPE_OPE);

    private static Item registerFruit(DevilFruit fruit) {
        ResourceKey<Item> key = ResourceKey.create(Registries.ITEM, fruit.id());
        Item item = new DevilFruitItem(fruit, new Item.Properties()
                .setId(key)
                .stacksTo(1)
                .food(new FoodProperties.Builder().alwaysEdible().build()));
        Registry.register(BuiltInRegistries.ITEM, key, item);
        FRUIT_ITEMS.put(fruit, item);
        return item;
    }

    public static Map<DevilFruit, Item> fruitItems() { return FRUIT_ITEMS; }

    public static void register() {}
}
