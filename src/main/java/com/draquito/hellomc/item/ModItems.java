package com.draquito.hellomc.item;

import com.draquito.hellomc.HelloMC;
import com.draquito.hellomc.item.custom.StupidWandItem;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(HelloMC.MOD_ID);

    public static final DeferredItem<Item> STUPID_WAND = ITEMS.register("stupid_wand", () -> new StupidWandItem(new Item.Properties()));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}


