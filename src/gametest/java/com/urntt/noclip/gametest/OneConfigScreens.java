package com.urntt.noclip.gametest;

import org.polyfrost.oneconfig.api.ui.v1.OneConfigUI;

/**
 * Opens OneConfig's own screens for the tests. Only call it while OneConfig is installed: this class references
 * OneConfig, so it must not be loaded otherwise.
 */
final class OneConfigScreens {
	private OneConfigScreens() {
	}

	/** Opens OneConfig's mod list, where the mod's card shows the main toggle. */
	static void openModList() {
		OneConfigUI.open();
	}
}
