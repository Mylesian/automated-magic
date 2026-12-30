package io.github.mylesian.automatedmagic.common.registries;

import io.github.mylesian.automatedmagic.common.AutomatedMagic;
import io.redspace.ironsspellbooks.api.attribute.MagicPercentAttribute;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class Attributes {
    public static final DeferredRegister<Attribute> ATTRIBUTES = DeferredRegister.create(Registries.ATTRIBUTE, AutomatedMagic.MOD_ID);

    public static final DeferredHolder<Attribute, Attribute> MACHINA_SPELL_POWER = ATTRIBUTES.register("machina_spell_power",
            () -> (new MagicPercentAttribute("attribute.automatedmagic.machina_spell_power",
                    1.0, -100.0, 100.0)));

    public static final DeferredHolder<Attribute, Attribute> MACHINA_MAGIC_RESIST = ATTRIBUTES.register("machina_magic_resist",
            () -> (new MagicPercentAttribute("attribute.automatedmagic.machina_magic_resist",
                    1.0, -100.0, 100.0)));
}
