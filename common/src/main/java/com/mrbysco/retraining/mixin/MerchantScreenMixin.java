package com.mrbysco.retraining.mixin;

import com.mrbysco.retraining.CommonRetraining;
import com.mrbysco.retraining.platform.Services;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.MerchantScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.MerchantMenu;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(MerchantScreen.class)
public abstract class MerchantScreenMixin extends AbstractContainerScreen<MerchantMenu> {

	public MerchantScreenMixin(MerchantMenu container, Inventory playerInventory, Component textComponent) {
		super(container, playerInventory, textComponent);
	}

	@Override
	protected void init() {
		super.init();
		if (CommonRetraining.isVillager) {
			this.addRenderableWidget(Button.builder(Component.literal("\u27f3"), (button) -> {
				Services.PLATFORM.sendResetTradesMessage();
			}).bounds(width / 2 + 112, height / 2 - 78, 20, 20).build());
		}
	}
}
