package io.github.mylesian.automatedmagic.client;

import io.github.mylesian.automatedmagic.common.AutomatedMagic;
import io.github.mylesian.automatedmagic.common.registries.FluidRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.FastColor;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.extensions.common.IClientFluidTypeExtensions;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import javax.annotation.ParametersAreNonnullByDefault;

@EventBusSubscriber(modid = AutomatedMagic.MOD_ID, value = Dist.CLIENT)
public class Events {
    @SubscribeEvent
    static void onRegisterClientExtensionsEvent(RegisterClientExtensionsEvent event){
        event.registerFluidType(
                new IClientFluidTypeExtensions() {
                    final ResourceLocation ARCANE_FLUID_STILL = ResourceLocation.withDefaultNamespace("block/water_still");
                    final ResourceLocation ARCANE_FLUID_FLOWING = ResourceLocation.withDefaultNamespace("block/water_flow");
                    final ResourceLocation ARCANE_FLUID_OVERLAY = ResourceLocation.withDefaultNamespace("block/water_overlay");

                    @Override @NotNull
                    public ResourceLocation getStillTexture() {
                        return ARCANE_FLUID_STILL;
                    }

                    @Override @NotNull
                    public ResourceLocation getFlowingTexture() {
                        return ARCANE_FLUID_FLOWING;
                    }

                    @Override
                    public ResourceLocation getOverlayTexture() {
                        return ARCANE_FLUID_OVERLAY;
                    }

                    @Override
                    public int getTintColor() {
                        return FastColor.ABGR32.color(255, 91, 10, 228);
                    }
                },
                FluidRegistries.ARCANE_FLUID_TYPE
        );
    }

}
