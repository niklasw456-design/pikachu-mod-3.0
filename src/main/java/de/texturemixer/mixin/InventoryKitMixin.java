package de.texturemixer.mixin;

import de.texturemixer.Kits;
import de.texturemixer.MixerConfig;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.Slot;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Zeichnet das Kit-Hologramm auf die Inventarplätze, wenn ein Inventar (oder eine Kiste) offen ist. */
@Mixin(AbstractContainerScreen.class)
public abstract class InventoryKitMixin {
    @Shadow
    protected int leftPos;
    @Shadow
    protected int topPos;

    @Inject(method = "extractRenderState", at = @At("RETURN"), require = 0)
    private void texturemixer$kit(GuiGraphicsExtractor ctx, int mouseX, int mouseY, float delta, CallbackInfo ci) {
        MixerConfig.Kit kit = Kits.active();
        if (kit == null) return;
        Object self = this;
        if (self instanceof CreativeModeInventoryScreen) return;
        AbstractContainerMenu menu = ((AbstractContainerScreen<?>) self).getMenu();
        for (Slot slot : menu.slots) {
            if (!(slot.container instanceof Inventory)) continue;
            Kits.slot(ctx, kit, slot.getContainerSlot(), slot.getItem(), leftPos + slot.x, topPos + slot.y);
        }
    }
}
