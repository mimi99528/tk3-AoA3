package com.tk3aoa3.tk3aoa3.registry;

import com.tk3aoa3.tk3aoa3.TinkersAoA3;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

public class ModBlocks {
    public static final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(ForgeRegistries.BLOCKS, TinkersAoA3.MODID);

    private static final Map<String, RegistryObject<LiquidBlock>> fluidBlocks = new HashMap<>();

    /** Called by ModFluids.props() to get or create the LiquidBlock for a molten fluid. */
    public static synchronized Supplier<? extends LiquidBlock> fluidBlock(String fluidName) {
        return fluidBlocks.computeIfAbsent(fluidName, name -> {
            Supplier<FlowingFluid> fluidSupplier = switch (name) {
                case "molten_limonite" -> ModFluids.MOLTEN_LIMONITE;
                case "molten_jade" -> ModFluids.MOLTEN_JADE;
                case "molten_emberstone" -> ModFluids.MOLTEN_EMBERSTONE;
                case "molten_blazium" -> ModFluids.MOLTEN_BLAZIUM;
                case "molten_baronyte" -> ModFluids.MOLTEN_BARONYTE;
                case "molten_elecanium" -> ModFluids.MOLTEN_ELECANIUM;
                case "molten_ghastly" -> ModFluids.MOLTEN_GHASTLY;
                case "molten_lyon" -> ModFluids.MOLTEN_LYON;
                case "molten_mystite" -> ModFluids.MOLTEN_MYSTITE;
                case "molten_varsium" -> ModFluids.MOLTEN_VARSIUM;
                case "molten_bloodstone" -> ModFluids.MOLTEN_BLOODSTONE;
                case "molten_crystallite" -> ModFluids.MOLTEN_CRYSTALLITE;
                case "molten_shyregem" -> ModFluids.MOLTEN_SHYREGEM;
                case "molten_shyrestone" -> ModFluids.MOLTEN_SHYRESTONE;
                default -> throw new IllegalArgumentException("Unknown fluid block: " + name);
            };
            return BLOCKS.register(name, () -> new LiquidBlock(fluidSupplier, Block.Properties.of()
                    .noCollission().strength(100f).noLootTable().lightLevel(s -> 15)));
        });
    }
}
