package com.serilum.oreharvester.networking.packets;

import com.natamus.collective.implementations.networking.data.PacketContext;
import com.serilum.oreharvester.util.Reference;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;

public class ModInstalledPacket {
	public static final ResourceLocation CHANNEL = ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "mod_installed_packet");

	public ModInstalledPacket() {
	}

	public static ModInstalledPacket decode(FriendlyByteBuf buf) {
		return new ModInstalledPacket();
	}

	public void encode(FriendlyByteBuf buf) {
	}

	public static void handle(PacketContext<ModInstalledPacket> ctx) {
	}
}
