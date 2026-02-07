package kettle4boilin.featherslogfix.mixin;

import com.elenai.feathers.api.FeathersHelper;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(value = FeathersHelper.class, remap = false)
public class FeathersHelperMixin {
    /*
        Disables the warning where feather attempts to calculate armor weights for non-armor items.
        Feather spams the log whenever the player equips something that isn't armor, e.g. elytra or skull.
    */
    @Redirect(
        method = "getArmorWeightByStack(Lnet/minecraft/world/item/ItemStack;)I",
        at = @At(
            value = "INVOKE",
            target = "Lorg/apache/logging/log4j/Logger;warn(Ljava/lang/String;)V"
        ),
        remap = false
    )
    private static void featherslogfix$disableWarn(org.apache.logging.log4j.Logger logger, String msg) {}
}