package io.github.mylesian.automatedmagic.common.fluids;

import io.github.mylesian.automatedmagic.common.registries.Blocks;
import io.github.mylesian.automatedmagic.common.registries.Fluids;
import io.github.mylesian.automatedmagic.common.registries.Items;
import net.minecraft.sounds.SoundEvents;
import net.neoforged.neoforge.common.SoundActions;
import net.neoforged.neoforge.fluids.BaseFlowingFluid;
import net.neoforged.neoforge.fluids.FluidType;
import org.jetbrains.annotations.NotNull;

public class ArcaneFluid {
    public static final BaseFlowingFluid.Properties PROPERTIES = new BaseFlowingFluid.Properties(
            Fluids.ARCANE_FLUID_TYPE,
            Fluids.ARCANE_FLUID,
            Fluids.ARCANE_FLUID_FLOWING
    )
            .block(Blocks.ARCANE_FLUID_BLOCK);

    public static BaseFlowingFluid.Flowing FLOWING = new BaseFlowingFluid.Flowing(PROPERTIES);
    public static BaseFlowingFluid.Source SOURCE= new BaseFlowingFluid.Source(PROPERTIES){
        @Override @NotNull
        public net.minecraft.world.item.Item getBucket() {
            return Items.ARCANE_FLUID_BUCKET.get();
        }
    };



    public static class Type extends FluidType{
        public Type() {
            super(Properties.create()
                    .canExtinguish(true)
                    .canConvertToSource(false)
                    .sound(SoundActions.BUCKET_FILL, SoundEvents.BUCKET_FILL)
                    .sound(SoundActions.BUCKET_EMPTY, SoundEvents.BUCKET_EMPTY));
        }
    }
}
