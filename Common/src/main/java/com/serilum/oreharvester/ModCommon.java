package com.serilum.oreharvester;

import com.serilum.oreharvester.config.ConfigHandler;
import com.serilum.oreharvester.networking.PacketRegistration;
import com.serilum.oreharvester.util.Util;

public class ModCommon {

	public static void init() {
		ConfigHandler.initConfig();
		load();
	}

	private static void load() {
		new PacketRegistration().init();

		Util.movePickaxeBlacklistFileIntoConfig();
	}
}
