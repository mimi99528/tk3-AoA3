package com.tk3aoa3.tk3aoa3.material;

import com.tk3aoa3.tk3aoa3.TinkersAoA3;
import slimeknights.tconstruct.library.materials.definition.MaterialId;

public class Tk3Materials {
    private static MaterialId id(String name) {
        return new MaterialId(TinkersAoA3.MODID, name);
    }

    // 主世界矿物 (Tier 2-3)
    public static final MaterialId LIMONITE    = id("limonite");
    public static final MaterialId JADE        = id("jade");

    // 下界矿物 (Tier 3)
    public static final MaterialId EMBERSTONE  = id("emberstone");
    public static final MaterialId BLAZIUM     = id("blazium");

    // Baron Realm 矿物 (Tier 3)
    public static final MaterialId BARONYTE    = id("baronyte");

    // 维度矿物 (Tier 3-4)
    public static final MaterialId ELECANIUM   = id("elecanium");
    public static final MaterialId GHASTLY     = id("ghastly");
    public static final MaterialId LYON        = id("lyon");
    public static final MaterialId MYSTITE     = id("mystite");
    public static final MaterialId VARSIUM     = id("varsium");
    public static final MaterialId BLOODSTONE  = id("bloodstone");
    public static final MaterialId CRYSTALLITE = id("crystallite");

    // Shyrelands 终局矿物 (Tier 4)
    public static final MaterialId SHYREGEM    = id("shyregem");
    public static final MaterialId SHYRESTONE  = id("shyrestone");
}
