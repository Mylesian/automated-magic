package io.github.mylesian.automatedmagic.common.util;

import io.github.mylesian.automatedmagic.common.AutomatedMagic;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.damagesource.DamageScaling;
import net.minecraft.world.damagesource.DamageType;

public class DamageTypes {
    public static final ResourceKey<DamageType> MACHINA_MAGIC = ResourceKey.create(Registries.DAMAGE_TYPE,
            ResourceLocation.fromNamespaceAndPath(AutomatedMagic.MOD_ID, "machina_magic"));

    public static void bootstrap(BootstrapContext<DamageType> context){
        context.register(MACHINA_MAGIC, new DamageType(MACHINA_MAGIC.location().getPath(), DamageScaling.WHEN_CAUSED_BY_LIVING_NON_PLAYER, 0f));
    }
}
