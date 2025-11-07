package com.example.dirtsword.item;

import com.example.dirtsword.DirtSwordMod;
import com.example.dirtsword.item.custom.DirtSword;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.item.ToolMaterial;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;

import java.util.function.Function;

public class ModItems {
    public static final Item DIRT_SWORD = registerItem(
            setting -> new DirtSword(setting.sword(ToolMaterial.NETHERITE, -3f, -2.4f)));

    private static Item registerItem(Function<Item.Settings, Item> function) {
        return Registry.register(Registries.ITEM, Identifier.of(DirtSwordMod.MOD_ID, "dirt_sword"),
                function.apply(new Item.Settings().registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(DirtSwordMod.MOD_ID, "dirt_sword")))));
    }

    public static void registerModItems() {
        DirtSwordMod.LOGGER.info("Registering Mod Items for " + DirtSwordMod.MOD_ID);

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.COMBAT).register(entries -> entries.add(DIRT_SWORD));
    }
}
