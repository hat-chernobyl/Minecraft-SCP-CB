package net.lanna.scp.item.custom;

import net.minecraft.stats.Stats;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ItemSteerable;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;

public class UsableItem<T extends Entity & ItemSteerable> extends Item {
    private final EntityType<T> canInteractWith;
    private final int consumeItemDamage;

    public UsableItem(Item.Properties pProperties, EntityType<T> pCanInteractWith, int pConsumeItemDamage) {
        super(pProperties);
        this.canInteractWith = pCanInteractWith;
        this.consumeItemDamage = pConsumeItemDamage;
    }

    public InteractionResultHolder<ItemStack> use(Level pLevel, Player pPlayer, InteractionHand pHand) {
        ItemStack $$3 = pPlayer.getItemInHand(pHand);
        if (pLevel.isClientSide) {
            return InteractionResultHolder.pass($$3);
        } else {
            Entity $$4 = pPlayer.getControlledVehicle();
            if (pPlayer.isPassenger() && $$4 instanceof ItemSteerable) {
                ItemSteerable $$5 = (ItemSteerable)$$4;
                if ($$4.getType() == this.canInteractWith && $$5.boost()) {
                    $$3.hurtAndBreak(this.consumeItemDamage, pPlayer, (p_41312_) -> {
                        p_41312_.broadcastBreakEvent(pHand);
                    });
                    if ($$3.isEmpty()) {
                        ItemStack $$6 = new ItemStack(Items.FISHING_ROD);
                        $$6.setTag($$3.getTag());
                        return InteractionResultHolder.success($$6);
                    }

                    return InteractionResultHolder.success($$3);
                }
            }

            pPlayer.awardStat(Stats.ITEM_USED.get(this));
            return InteractionResultHolder.pass($$3);
        }
    }
}
