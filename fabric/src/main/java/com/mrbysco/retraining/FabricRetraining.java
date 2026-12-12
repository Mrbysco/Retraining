package com.mrbysco.retraining;

import com.mrbysco.retraining.config.RetrainingConfig;
import com.mrbysco.retraining.messages.ResetTradesPayload;
import com.mrbysco.retraining.messages.UpdatePayload;
import fuzs.forgeconfigapiport.fabric.api.v6.client.ConfigScreenFactoryRegistry;
import fuzs.forgeconfigapiport.fabric.fml.config.ModConfig;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;

public class FabricRetraining implements ModInitializer {
	@Override
	public void onInitialize() {
		fuzs.forgeconfigapiport.fabric.api.v6.ConfigRegistry.INSTANCE.register(Constants.MOD_ID, ModConfig.Type.LOCAL, RetrainingConfig.commonSpec);
		ConfigScreenFactoryRegistry.INSTANCE.register(Constants.MOD_ID);

		CommonRetraining.init();

		PayloadTypeRegistry.clientboundPlay().register(UpdatePayload.ID, UpdatePayload.CODEC);
		PayloadTypeRegistry.serverboundPlay().register(ResetTradesPayload.ID, ResetTradesPayload.CODEC);
		ServerPlayNetworking.registerGlobalReceiver(ResetTradesPayload.ID, (payload, context) -> {
			context.server().execute(() -> {
				CommonRetraining.resetTrades(context.player());
			});
		});
	}
}
