package com.tk3aoa3.tk3aoa3.datagen;

import com.tk3aoa3.tk3aoa3.material.Tk3Materials;
import net.minecraft.data.PackOutput;
import slimeknights.tconstruct.library.data.material.AbstractMaterialDataProvider;

public class ModMaterialProvider extends AbstractMaterialDataProvider {

    public ModMaterialProvider(PackOutput output, String modid) {
        super(output);
    }

    @Override
    public String getName() {
        return "Tinkers AoA3 Materials";
    }

    @Override
    protected void addMaterials() {
        addMaterial(Tk3Materials.LIMONITE,    2, ORDER_WEAPON + ORDER_GENERAL, true);
        addMaterial(Tk3Materials.JADE,        3, ORDER_GENERAL, true);
        addMaterial(Tk3Materials.EMBERSTONE,  3, ORDER_HARVEST, true);
        addMaterial(Tk3Materials.BLAZIUM,     3, ORDER_WEAPON, true);
        addMaterial(Tk3Materials.BARONYTE,    3, ORDER_WEAPON + ORDER_GENERAL, true);
        addMaterial(Tk3Materials.ELECANIUM,   3, ORDER_WEAPON + ORDER_GENERAL, true);
        addMaterial(Tk3Materials.GHASTLY,     3, ORDER_WEAPON + ORDER_GENERAL, true);
        addMaterial(Tk3Materials.LYON,        4, ORDER_WEAPON, true);
        addMaterial(Tk3Materials.MYSTITE,     3, ORDER_WEAPON + ORDER_GENERAL, true);
        addMaterial(Tk3Materials.VARSIUM,     3, ORDER_HARVEST, true);
        addMaterial(Tk3Materials.BLOODSTONE,  3, ORDER_WEAPON, true);
        addMaterial(Tk3Materials.CRYSTALLITE, 3, ORDER_HARVEST + ORDER_GENERAL, true);
        addMaterial(Tk3Materials.SHYREGEM,    4, ORDER_WEAPON + ORDER_HARVEST + ORDER_GENERAL, true);
        addMaterial(Tk3Materials.SHYRESTONE,  4, ORDER_WEAPON + ORDER_HARVEST + ORDER_GENERAL, true);
    }
}
