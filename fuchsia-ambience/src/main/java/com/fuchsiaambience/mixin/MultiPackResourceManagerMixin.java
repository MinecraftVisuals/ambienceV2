package com.fuchsiaambience.mixin;

import java.util.List;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.MultiPackResourceManager;
import net.minecraft.server.packs.resources.Resource;

/** Makes vanilla item artwork independent of active pack overrides. */
@Mixin(MultiPackResourceManager.class)
public abstract class MultiPackResourceManagerMixin {

    @Inject(method = "getResourceStack", at = @At("RETURN"), cancellable = true)
    private void fuchsiaAmbience$preferVanillaItemTexture(Identifier id,
            CallbackInfoReturnable<List<Resource>> cir) {
        if (!"minecraft".equals(id.getNamespace()) || !id.getPath().startsWith("textures/item/")) {
            return;
        }

        List<Resource> resources = cir.getReturnValue();
        // Resource stacks are ordered from lowest to highest pack priority;
        // the first entry is the base Minecraft asset when one exists.
        if (!resources.isEmpty()) {
            cir.setReturnValue(List.of(resources.getFirst()));
        }
    }
}
