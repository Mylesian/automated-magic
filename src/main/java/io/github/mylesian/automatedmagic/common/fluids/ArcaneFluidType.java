package io.github.mylesian.automatedmagic.common.fluids;

import net.minecraft.sounds.SoundEvents;
import net.neoforged.neoforge.common.SoundActions;
import net.neoforged.neoforge.fluids.FluidType;

public class ArcaneFluidType extends FluidType {
    public ArcaneFluidType() {
        super(Properties.create()
                .canExtinguish(true)
                .canConvertToSource(false)
                .sound(SoundActions.BUCKET_FILL, SoundEvents.BUCKET_FILL)
                .sound(SoundActions.BUCKET_EMPTY, SoundEvents.BUCKET_EMPTY));
    }
}
