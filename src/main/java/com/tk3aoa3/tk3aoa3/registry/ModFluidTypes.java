package com.tk3aoa3.tk3aoa3.registry;

import com.tk3aoa3.tk3aoa3.TinkersAoA3;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.client.extensions.common.IClientFluidTypeExtensions;
import net.minecraftforge.fluids.FluidType;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

import java.util.function.Consumer;

public class ModFluidTypes {
    public static final DeferredRegister<FluidType> FLUID_TYPES =
            DeferredRegister.create(new ResourceLocation("forge", "fluid_type"), TinkersAoA3.MODID);

    // @formatter:off
    public static final RegistryObject<FluidType> MOLTEN_LIMONITE    = register("molten_limonite",    0xFF8B4513,  800,  8);
    public static final RegistryObject<FluidType> MOLTEN_JADE        = register("molten_jade",        0xFF00A86B,  850,  9);
    public static final RegistryObject<FluidType> MOLTEN_EMBERSTONE  = register("molten_emberstone",  0xFFCC3300, 1000, 12);
    public static final RegistryObject<FluidType> MOLTEN_BLAZIUM     = register("molten_blazium",     0xFFFF6600, 1200, 14);
    public static final RegistryObject<FluidType> MOLTEN_BARONYTE    = register("molten_baronyte",    0xFF8B0000,  850,  9);
    public static final RegistryObject<FluidType> MOLTEN_ELECANIUM   = register("molten_elecanium",   0xFF4488FF,  900, 10);
    public static final RegistryObject<FluidType> MOLTEN_GHASTLY     = register("molten_ghastly",     0xFFAAAAAA,  800,  7);
    public static final RegistryObject<FluidType> MOLTEN_LYON        = register("molten_lyon",        0xFFC0C0C0,  950, 10);
    public static final RegistryObject<FluidType> MOLTEN_MYSTITE     = register("molten_mystite",     0xFF9933FF,  850,  8);
    public static final RegistryObject<FluidType> MOLTEN_VARSIUM     = register("molten_varsium",     0xFF556B2F,  850,  7);
    public static final RegistryObject<FluidType> MOLTEN_BLOODSTONE  = register("molten_bloodstone",  0xFFDC143C,  900, 10);
    public static final RegistryObject<FluidType> MOLTEN_CRYSTALLITE = register("molten_crystallite", 0xFFFF69B4,  750, 15);
    public static final RegistryObject<FluidType> MOLTEN_SHYREGEM    = register("molten_shyregem",    0xFFFFD700, 1000, 15);
    public static final RegistryObject<FluidType> MOLTEN_SHYRESTONE  = register("molten_shyrestone",  0xFFDDA0DD, 1000, 12);
    // @formatter:on

    private static RegistryObject<FluidType> register(String name, int color, int temperature, int lightLevel) {
        return FLUID_TYPES.register(name, () -> new FluidType(FluidType.Properties.create()
                .descriptionId("fluid.tk3aoa3." + name)
                .density(2000).viscosity(10000).temperature(temperature).lightLevel(lightLevel)
                .canSwim(false).canDrown(false)
        ) {
            @Override
            public void initializeClient(Consumer<IClientFluidTypeExtensions> consumer) {
                consumer.accept(new IClientFluidTypeExtensions() {
                    private static final ResourceLocation STILL   = new ResourceLocation("block/water_still");
                    private static final ResourceLocation FLOWING = new ResourceLocation("block/water_flow");

                    @Override
                    public ResourceLocation getStillTexture()    { return STILL; }
                    @Override
                    public ResourceLocation getFlowingTexture()  { return FLOWING; }
                    @Override
                    public int getTintColor()                    { return color; }
                });
            }
        });
    }
}
