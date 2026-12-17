package com.serilum.oreharvester.networking;

import com.natamus.collective.implementations.networking.api.Network;
import com.serilum.oreharvester.networking.packets.ModInstalledPacket;

public class PacketRegistration {

	public void init() {
		initClientPackets();
	}

	private void initClientPackets() {
		Network.registerPacket(ModInstalledPacket.CHANNEL, ModInstalledPacket.class, ModInstalledPacket::encode, ModInstalledPacket::decode, ModInstalledPacket::handle);
	}
}
