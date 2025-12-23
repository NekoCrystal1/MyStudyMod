package com.xiao_hei_hand.mystudymod.item;

import com.xiao_hei_hand.mystudymod.MyStudyMod;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.util.Identifier;

public class MyModeItem {
    private static final Item TEST_ITEM = registerITem("test_item", new Item(new Item.Settings()));
    private static Item registerITem(String id, Item item)
    {
//        return Registry.register(Registries.ITEM, RegistryKey.of(Registries.ITEM.getKey(), Identifier.of(MyStudyMod.MOD_ID, id)), item);
        return Registry.register(Registries.ITEM, Identifier.of(MyStudyMod.MOD_ID, id), item);
    }
    public static void registerModItems()
    {
        MyStudyMod.LOGGER.info("Registering Items");
    }
}
