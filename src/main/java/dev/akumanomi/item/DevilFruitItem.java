package dev.akumanomi.item;

import dev.akumanomi.data.ModAttachments;
import dev.akumanomi.fruit.DevilFruit;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class DevilFruitItem extends Item {
    private final DevilFruit fruit;

    public DevilFruitItem(DevilFruit fruit, Properties properties) {
        super(properties);
        this.fruit = fruit;
    }

    public DevilFruit getFruit() { return fruit; }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        if (ModAttachments.hasFruit(player)) {
            if (!level.isClientSide()) {
                player.displayClientMessage(Component.translatable("message.akumanomi.already_has_fruit"), true);
            }
            return InteractionResult.FAIL;
        }
        return super.use(level, player, hand);
    }

    @Override
    public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity entity) {
        if (!level.isClientSide() && entity instanceof Player player) {
            ModAttachments.setFruit(player, fruit);
            player.displayClientMessage(
                    Component.translatable("message.akumanomi.fruit_eaten", Component.translatable(fruit.translationKey())), true);
        }
        return super.finishUsingItem(stack, level, entity);
    }
}
