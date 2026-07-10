package com.tk3aoa3.tk3aoa3.datagen;

import com.tk3aoa3.tk3aoa3.TinkersAoA3;
import net.minecraft.data.DataGenerator;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.data.event.GatherDataEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = TinkersAoA3.MODID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class ModDataGen {

    @SubscribeEvent
    public static void gatherData(GatherDataEvent event) {
        DataGenerator gen = event.getGenerator();
        ExistingFileHelper helper = event.getExistingFileHelper();

        gen.addProvider(event.includeServer(), new ModMaterialProvider(gen.getPackOutput(), TinkersAoA3.MODID));
        gen.addProvider(event.includeServer(), new ModRecipeProvider(gen.getPackOutput()));
    }
}
