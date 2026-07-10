package com.tk3aoa3.tk3aoa3.registry;

import com.tk3aoa3.tk3aoa3.TinkersAoA3;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class ModCreativeTab {
    public static final DeferredRegister<CreativeModeTab> TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, TinkersAoA3.MODID);

    public static final RegistryObject<CreativeModeTab> MAIN_TAB = TABS.register("main",
            () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup." + TinkersAoA3.MODID))
                    .icon(() -> new ItemStack(net.minecraft.world.item.Items.IRON_PICKAXE))
                    .displayItems((params, output) -> {
                        output.accept(ModItems.fluidBucket("molten_limonite").get());
                        output.accept(ModItems.fluidBucket("molten_jade").get());
                        output.accept(ModItems.fluidBucket("molten_emberstone").get());
                        output.accept(ModItems.fluidBucket("molten_blazium").get());
                        output.accept(ModItems.fluidBucket("molten_baronyte").get());
                        output.accept(ModItems.fluidBucket("molten_elecanium").get());
                        output.accept(ModItems.fluidBucket("molten_ghastly").get());
                        output.accept(ModItems.fluidBucket("molten_lyon").get());
                        output.accept(ModItems.fluidBucket("molten_mystite").get());
                        output.accept(ModItems.fluidBucket("molten_varsium").get());
                        output.accept(ModItems.fluidBucket("molten_bloodstone").get());
                        output.accept(ModItems.fluidBucket("molten_crystallite").get());
                        output.accept(ModItems.fluidBucket("molten_shyregem").get());
                        output.accept(ModItems.fluidBucket("molten_shyrestone").get());
                    })
                    .build()
    );
}
