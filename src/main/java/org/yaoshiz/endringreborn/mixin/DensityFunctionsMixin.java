package org.yaoshiz.endringreborn.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.util.Mth;
import net.minecraft.world.level.levelgen.DensityFunctions;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

@Mixin(DensityFunctions.EndIslandDensityFunction.class)
public abstract class DensityFunctionsMixin {
    @ModifyConstant(
            method = "getHeightValue",
            constant = @Constant(floatValue = -100.0F)
    )
    private static float modifyDoff(float constant, @Local(argsOnly = true, name = "sectionX") int sectionX, @Local(argsOnly = true, name = "sectionZ") int sectionZ) {
        return 100.0F - Mth.sqrt(sectionX * sectionX + sectionZ * sectionZ) * 8.0F;
    }
}
