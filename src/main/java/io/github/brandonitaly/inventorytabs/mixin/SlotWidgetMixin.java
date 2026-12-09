package io.github.brandonitaly.inventorytabs.mixin;

import org.spongepowered.asm.mixin.Mixin;

//? if >=26.4 {
/*import io.github.brandonitaly.inventorytabs.CarriedItemTransfer;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.inventory.SlotWidget;
import net.minecraft.world.inventory.Slot;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(SlotWidget.class)
public abstract class SlotWidgetMixin {
    @Shadow public abstract Slot slot();

    @Inject(method = {"extractWidgetRenderState", "extractTooltipForNextRenderPass"}, at = @At("HEAD"), cancellable = true)
    private void hideTemporaryStash(GuiGraphicsExtractor context, CallbackInfo ci) {
        if (CarriedItemTransfer.hideStashSlot(slot())) ci.cancel();
    }
}
*///?} else {
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;

@Mixin(AbstractContainerScreen.class)
public abstract class SlotWidgetMixin {
}
//?}
