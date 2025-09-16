package net.delroy.battle_blocks.item;

import net.delroy.battle_blocks.Battle_Blocks;
import net.minecraft.world.item.Item;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
//Deffered Register is a list where the items come from

public class ModItemsClass {

    public static final DeferredRegister<Item> ITEMS =
        DeferredRegister.create(ForgeRegistries.ITEMS, Battle_Blocks.MOD_ID);

public static  final RegistryObject<Item> CatFood = ITEMS.register("Cat food",
        ()-> new Item(new Item.Properties()));

public static void register(IEventBus eventBus){
    ITEMS.register(eventBus);


}





}

