package io.github.mylesian.automatedmagic.common.registries;

import com.simibubi.create.AllSoundEvents;
import io.github.mylesian.automatedmagic.common.AutomatedMagic;
import io.github.mylesian.automatedmagic.common.util.DamageTypes;
import io.github.mylesian.automatedmagic.common.util.ModTags;
import io.redspace.ironsspellbooks.api.registry.SchoolRegistry;
import io.redspace.ironsspellbooks.api.spells.SchoolType;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class Spells {
    public static final DeferredRegister<SchoolType> SPELL_SCHOOLS = DeferredRegister.create(SchoolRegistry.REGISTRY, AutomatedMagic.MOD_ID);

    public static final DeferredHolder<SchoolType, SchoolType> MACHINA =
            SPELL_SCHOOLS.register("machina", () -> new SchoolType(
                    ResourceLocation.fromNamespaceAndPath(AutomatedMagic.MOD_ID, "machina"),
                    ModTags.MACHINA_FOCUS,
                    Component.translatable("school.automatedmagic.machina"),
                    Attributes.MACHINA_SPELL_POWER,
                    Attributes.MACHINA_MAGIC_RESIST,
                    AllSoundEvents.STEAM.getMainEventHolder(),
                    DamageTypes.MACHINA_MAGIC
            ));
}
