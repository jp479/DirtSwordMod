package com.example.dirtsword.item.custom;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

public class DirtSword extends Item {
    public DirtSword(Settings settings) {
        super(settings);
    }

    @Override
    public void postHit(ItemStack stack, LivingEntity target, LivingEntity attacker) {
        if (!attacker.getWorld().isClient) {
            target.addStatusEffect(new StatusEffectInstance(StatusEffects.WEAKNESS, 250, 254));
            target.addStatusEffect(new StatusEffectInstance(StatusEffects.SLOWNESS, 250, 254));
            target.addStatusEffect(new StatusEffectInstance(StatusEffects.BLINDNESS, 250, 254));
            target.addStatusEffect(new StatusEffectInstance(StatusEffects.MINING_FATIGUE, 250, 254));
            target.addStatusEffect(new StatusEffectInstance(StatusEffects.NAUSEA, 250, 254));
        }
    }
}
