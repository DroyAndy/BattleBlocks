package net.delroy.battle_blocks.entity;

import net.delroy.battle_blocks.Battle_Blocks;
import net.delroy.battle_blocks.entity.custom.BasicCat;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModEntities {
public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, Battle_Blocks.MOD_ID);


public static final RegistryObject<EntityType<BasicCat>> Cat =
ENTITY_TYPES.register("Cat",  () -> EntityType.Builder.of(BasicCat::new, MobCategory.CREATURE )
        .sized(1,1). build("Cat"));
public static void register(IEventBus eventBus){
    ENTITY_TYPES.register(eventBus);

}
}


