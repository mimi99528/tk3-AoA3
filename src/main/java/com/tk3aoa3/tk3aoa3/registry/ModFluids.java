package com.tk3aoa3.tk3aoa3.registry;

import com.tk3aoa3.tk3aoa3.TinkersAoA3;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.world.level.material.Fluid;
import net.minecraftforge.fluids.FluidType;
import net.minecraftforge.fluids.ForgeFlowingFluid;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.function.Supplier;

public class ModFluids {
    public static final DeferredRegister<Fluid> FLUIDS =
            DeferredRegister.create(ForgeRegistries.FLUIDS, TinkersAoA3.MODID);

    // @formatter:off
    public static final RegistryObject<FlowingFluid> MOLTEN_LIMONITE       = regStill("molten_limonite");
    public static final RegistryObject<FlowingFluid> MOLTEN_LIMONITE_FLOWING = regFlow("molten_limonite");
    public static final RegistryObject<FlowingFluid> MOLTEN_JADE            = regStill("molten_jade");
    public static final RegistryObject<FlowingFluid> MOLTEN_JADE_FLOWING    = regFlow("molten_jade");
    public static final RegistryObject<FlowingFluid> MOLTEN_EMBERSTONE      = regStill("molten_emberstone");
    public static final RegistryObject<FlowingFluid> MOLTEN_EMBERSTONE_FLOWING = regFlow("molten_emberstone");
    public static final RegistryObject<FlowingFluid> MOLTEN_BLAZIUM         = regStill("molten_blazium");
    public static final RegistryObject<FlowingFluid> MOLTEN_BLAZIUM_FLOWING = regFlow("molten_blazium");
    public static final RegistryObject<FlowingFluid> MOLTEN_BARONYTE        = regStill("molten_baronyte");
    public static final RegistryObject<FlowingFluid> MOLTEN_BARONYTE_FLOWING = regFlow("molten_baronyte");
    public static final RegistryObject<FlowingFluid> MOLTEN_ELECANIUM       = regStill("molten_elecanium");
    public static final RegistryObject<FlowingFluid> MOLTEN_ELECANIUM_FLOWING = regFlow("molten_elecanium");
    public static final RegistryObject<FlowingFluid> MOLTEN_GHASTLY         = regStill("molten_ghastly");
    public static final RegistryObject<FlowingFluid> MOLTEN_GHASTLY_FLOWING = regFlow("molten_ghastly");
    public static final RegistryObject<FlowingFluid> MOLTEN_LYON            = regStill("molten_lyon");
    public static final RegistryObject<FlowingFluid> MOLTEN_LYON_FLOWING    = regFlow("molten_lyon");
    public static final RegistryObject<FlowingFluid> MOLTEN_MYSTITE         = regStill("molten_mystite");
    public static final RegistryObject<FlowingFluid> MOLTEN_MYSTITE_FLOWING = regFlow("molten_mystite");
    public static final RegistryObject<FlowingFluid> MOLTEN_VARSIUM         = regStill("molten_varsium");
    public static final RegistryObject<FlowingFluid> MOLTEN_VARSIUM_FLOWING = regFlow("molten_varsium");
    public static final RegistryObject<FlowingFluid> MOLTEN_BLOODSTONE      = regStill("molten_bloodstone");
    public static final RegistryObject<FlowingFluid> MOLTEN_BLOODSTONE_FLOWING = regFlow("molten_bloodstone");
    public static final RegistryObject<FlowingFluid> MOLTEN_CRYSTALLITE     = regStill("molten_crystallite");
    public static final RegistryObject<FlowingFluid> MOLTEN_CRYSTALLITE_FLOWING = regFlow("molten_crystallite");
    public static final RegistryObject<FlowingFluid> MOLTEN_SHYREGEM        = regStill("molten_shyregem");
    public static final RegistryObject<FlowingFluid> MOLTEN_SHYREGEM_FLOWING = regFlow("molten_shyregem");
    public static final RegistryObject<FlowingFluid> MOLTEN_SHYRESTONE      = regStill("molten_shyrestone");
    public static final RegistryObject<FlowingFluid> MOLTEN_SHYRESTONE_FLOWING = regFlow("molten_shyrestone");
    // @formatter:on

    private static RegistryObject<FlowingFluid> regStill(String name) {
        return FLUIDS.register(name, () -> new ForgeFlowingFluid.Source(props(name)));
    }

    private static RegistryObject<FlowingFluid> regFlow(String name) {
        return FLUIDS.register(name + "_flowing", () -> new ForgeFlowingFluid.Flowing(props(name)));
    }

    /** Creates fluid properties with lazy Supplier references to avoid circular resolution. */
    private static ForgeFlowingFluid.Properties props(String name) {
        return new ForgeFlowingFluid.Properties(
                fluidType(name),
                () -> stillFluid(name).get(),
                () -> flowingFluid(name).get()
        ).block(ModBlocks.fluidBlock(name)).bucket(ModItems.fluidBucket(name));
    }

    private static RegistryObject<FluidType> fluidType(String name) {
        return switch (name) {
            case "molten_limonite" -> ModFluidTypes.MOLTEN_LIMONITE;
            case "molten_jade" -> ModFluidTypes.MOLTEN_JADE;
            case "molten_emberstone" -> ModFluidTypes.MOLTEN_EMBERSTONE;
            case "molten_blazium" -> ModFluidTypes.MOLTEN_BLAZIUM;
            case "molten_baronyte" -> ModFluidTypes.MOLTEN_BARONYTE;
            case "molten_elecanium" -> ModFluidTypes.MOLTEN_ELECANIUM;
            case "molten_ghastly" -> ModFluidTypes.MOLTEN_GHASTLY;
            case "molten_lyon" -> ModFluidTypes.MOLTEN_LYON;
            case "molten_mystite" -> ModFluidTypes.MOLTEN_MYSTITE;
            case "molten_varsium" -> ModFluidTypes.MOLTEN_VARSIUM;
            case "molten_bloodstone" -> ModFluidTypes.MOLTEN_BLOODSTONE;
            case "molten_crystallite" -> ModFluidTypes.MOLTEN_CRYSTALLITE;
            case "molten_shyregem" -> ModFluidTypes.MOLTEN_SHYREGEM;
            case "molten_shyrestone" -> ModFluidTypes.MOLTEN_SHYRESTONE;
            default -> throw new IllegalArgumentException("Unknown fluid: " + name);
        };
    }

    private static RegistryObject<FlowingFluid> stillFluid(String name) {
        return switch (name) {
            case "molten_limonite" -> MOLTEN_LIMONITE;
            case "molten_jade" -> MOLTEN_JADE;
            case "molten_emberstone" -> MOLTEN_EMBERSTONE;
            case "molten_blazium" -> MOLTEN_BLAZIUM;
            case "molten_baronyte" -> MOLTEN_BARONYTE;
            case "molten_elecanium" -> MOLTEN_ELECANIUM;
            case "molten_ghastly" -> MOLTEN_GHASTLY;
            case "molten_lyon" -> MOLTEN_LYON;
            case "molten_mystite" -> MOLTEN_MYSTITE;
            case "molten_varsium" -> MOLTEN_VARSIUM;
            case "molten_bloodstone" -> MOLTEN_BLOODSTONE;
            case "molten_crystallite" -> MOLTEN_CRYSTALLITE;
            case "molten_shyregem" -> MOLTEN_SHYREGEM;
            case "molten_shyrestone" -> MOLTEN_SHYRESTONE;
            default -> throw new IllegalArgumentException("Unknown fluid: " + name);
        };
    }

    private static RegistryObject<FlowingFluid> flowingFluid(String name) {
        return switch (name) {
            case "molten_limonite" -> MOLTEN_LIMONITE_FLOWING;
            case "molten_jade" -> MOLTEN_JADE_FLOWING;
            case "molten_emberstone" -> MOLTEN_EMBERSTONE_FLOWING;
            case "molten_blazium" -> MOLTEN_BLAZIUM_FLOWING;
            case "molten_baronyte" -> MOLTEN_BARONYTE_FLOWING;
            case "molten_elecanium" -> MOLTEN_ELECANIUM_FLOWING;
            case "molten_ghastly" -> MOLTEN_GHASTLY_FLOWING;
            case "molten_lyon" -> MOLTEN_LYON_FLOWING;
            case "molten_mystite" -> MOLTEN_MYSTITE_FLOWING;
            case "molten_varsium" -> MOLTEN_VARSIUM_FLOWING;
            case "molten_bloodstone" -> MOLTEN_BLOODSTONE_FLOWING;
            case "molten_crystallite" -> MOLTEN_CRYSTALLITE_FLOWING;
            case "molten_shyregem" -> MOLTEN_SHYREGEM_FLOWING;
            case "molten_shyrestone" -> MOLTEN_SHYRESTONE_FLOWING;
            default -> throw new IllegalArgumentException("Unknown fluid: " + name);
        };
    }
}
