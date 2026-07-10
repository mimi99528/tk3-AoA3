package com.tk3aoa3.tk3aoa3.registry;

import com.tk3aoa3.tk3aoa3.TinkersAoA3;
import net.minecraftforge.eventbus.api.IEventBus;
import slimeknights.tconstruct.library.modifiers.Modifier;
import slimeknights.tconstruct.library.modifiers.util.ModifierDeferredRegister;

import java.util.function.Supplier;

/**
 * Only Java-backed modifiers with custom behavior are registered here.
 * All other modifiers (lightweight, balanced, chilling, blazing, demolishing,
 * brutal, arcane, tainted, radiant, unyielding) are defined purely via JSON
 * in data/tk3aoa3/tinkering/modifiers/.
 */
public class ModModifiers {

    public static final ModifierDeferredRegister MODIFIERS = ModifierDeferredRegister.create(TinkersAoA3.MODID);

    public static final Supplier<Modifier> VOLTAIC   = MODIFIERS.register("voltaic", VoltaicModifier::new);
    public static final Supplier<Modifier> VAMPIRIC  = MODIFIERS.register("vampiric", VampiricModifier::new);
    public static final Supplier<Modifier> PRISMATIC = MODIFIERS.register("prismatic", PrismaticModifier::new);

    public static void register(IEventBus bus) {
        MODIFIERS.register(bus);
    }
}
