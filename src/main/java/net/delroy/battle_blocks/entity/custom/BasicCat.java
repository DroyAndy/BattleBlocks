package net.delroy.battle_blocks.entity.custom;

import net.delroy.battle_blocks.entity.ModEntities;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

public class BasicCat extends Animal {

    public BasicCat(EntityType<? extends Animal> pEntityType, Level pLevel) {
        super(pEntityType, pLevel);
    }

    @Override
    protected void registerGoals() {
this.goalSelector.addGoal(0,new FloatGoal(this));


        this.goalSelector.addGoal(1, new BreedGoal(this,2.5));
        this.goalSelector.addGoal(2, new TemptGoal(this,3, Ingredient.of(Items.COOKED_CHICKEN),false));
        this.goalSelector.addGoal(3, new FollowParentGoal(this,2.5));
        this.goalSelector.addGoal(4, new LookAtPlayerGoal(this, Player.class,  3f));
        this.goalSelector.addGoal(5, new RandomLookAroundGoal(this));
        this.goalSelector.addGoal(6, new WaterAvoidingRandomStrollGoal(this,2.5));
    }

    public static AttributeSupplier.Builder creatattributes(){
return Animal.createLivingAttributes()
        .add(Attributes.MAX_HEALTH,20)
        .add(Attributes.ATTACK_DAMAGE,2)
        .add(Attributes.ATTACK_SPEED, 1 )
        .add(Attributes.ARMOR,1 );



}




    @Nullable
    @Override
    public  AgeableMob getBreedOffspring(ServerLevel pLevel, AgeableMob pOtherParent) {
        return ModEntities.Cat.get().create(pLevel);
    }

    @Override
    public boolean isFood(ItemStack pStack) {
        return pStack. is(Items.COOKED_CHICKEN);
    }
}

