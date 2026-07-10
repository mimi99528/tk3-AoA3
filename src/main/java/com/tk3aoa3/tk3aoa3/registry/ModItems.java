package com.tk3aoa3.tk3aoa3.registry;

import com.tk3aoa3.tk3aoa3.TinkersAoA3;
import net.minecraft.world.item.BucketItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, TinkersAoA3.MODID);

    private static final Map<String, RegistryObject<BucketItem>> buckets = new HashMap<>();

    /** Called by ModFluids.props() to get or create the BucketItem for a molten fluid. */
    public static synchronized Supplier<? extends BucketItem> fluidBucket(String fluidName) {
        return buckets.computeIfAbsent(fluidName, name -> {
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
                default -> throw new IllegalArgumentException("Unknown fluid bucket: " + name);
            };
            return ITEMS.register(name + "_bucket", () -> new BucketItem(fluidSupplier,
                    new Item.Properties().stacksTo(1)));
        });
    }
}
