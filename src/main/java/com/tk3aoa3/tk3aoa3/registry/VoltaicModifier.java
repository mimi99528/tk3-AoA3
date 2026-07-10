package com.tk3aoa3.tk3aoa3.registry;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import slimeknights.tconstruct.library.modifiers.Modifier;
import slimeknights.tconstruct.library.modifiers.ModifierEntry;
import slimeknights.tconstruct.library.modifiers.ModifierHooks;
import slimeknights.tconstruct.library.modifiers.hook.combat.MeleeHitModifierHook;
import slimeknights.tconstruct.library.module.ModuleHookMap;
import slimeknights.tconstruct.library.tools.context.ToolAttackContext;
import slimeknights.tconstruct.library.tools.nbt.IToolStackView;

import java.util.List;

/** Strikes nearby entities with lightning on melee hit during storms */
public class VoltaicModifier extends Modifier implements MeleeHitModifierHook {

    @Override
    public void afterMeleeHit(IToolStackView tool, ModifierEntry modifier, ToolAttackContext context, float damageDealt) {
        if (context.isFullyCharged()) {
            LivingEntity target = context.getLivingTarget();
            if (target != null && damageDealt > 0) {
                Level level = target.level();
                if (!level.isClientSide && level.isThundering()) {
                    float chance = 0.15f + (modifier.getLevel() * 0.10f);
                    if (RANDOM.nextFloat() < chance) {
                        AABB area = target.getBoundingBox().inflate(3.0);
                        List<LivingEntity> targets = level.getEntitiesOfClass(LivingEntity.class, area,
                                e -> e != target && e != context.getAttacker() && e.isAlive());
                        for (LivingEntity nearby : targets) {
                            if (RANDOM.nextFloat() < 0.3f) {
                                nearby.hurt(level.damageSources().lightningBolt(), 3.0f + modifier.getLevel());
                            }
                        }
                    }
                }
            }
        }
    }

    @Override
    protected void registerHooks(ModuleHookMap.Builder hookBuilder) {
        hookBuilder.addHook(this, ModifierHooks.MELEE_HIT);
    }
}
