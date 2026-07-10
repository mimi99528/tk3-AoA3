package com.tk3aoa3.tk3aoa3;

import com.mojang.logging.LogUtils;
import com.tk3aoa3.tk3aoa3.registry.ModBlocks;
import com.tk3aoa3.tk3aoa3.registry.ModCreativeTab;
import com.tk3aoa3.tk3aoa3.registry.ModFluidTypes;
import com.tk3aoa3.tk3aoa3.registry.ModFluids;
import com.tk3aoa3.tk3aoa3.registry.ModItems;
import com.tk3aoa3.tk3aoa3.registry.ModModifiers;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;

@Mod(TinkersAoA3.MODID)
public class TinkersAoA3 {
    public static final String MODID = "tk3aoa3";
    private static final Logger LOGGER = LogUtils.getLogger();

    public TinkersAoA3() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();

        ModFluidTypes.FLUID_TYPES.register(modEventBus);
        ModBlocks.BLOCKS.register(modEventBus);
        ModItems.ITEMS.register(modEventBus);
        ModFluids.FLUIDS.register(modEventBus);
        ModCreativeTab.TABS.register(modEventBus);
        ModModifiers.register(modEventBus);

        LOGGER.info("Tinkers AoA3 initialized!");
    }
}
