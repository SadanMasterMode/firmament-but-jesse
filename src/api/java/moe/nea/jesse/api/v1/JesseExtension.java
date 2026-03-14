package moe.nea.jesse.api.v1;

import net.minecraft.client.gui.navigation.ScreenRectangle;
import net.minecraft.client.gui.screens.Screen;

import java.util.Collection;
import java.util.List;

/**
 * An extension to jesse, allowing you to hook into jesses functions.
 *
 * <p>To register, set the entrypoint {@code jesse:v1} to an implementation of this class.</p>
 * @see #ENTRYPOINT_NAME
 */
public interface JesseExtension {

	/**
	 * Name of the entry point that should be used registering jesse extensions.
	 */
	String ENTRYPOINT_NAME = "jesse:v1";

	/**
	 * This method gets called during client initialization, if jesse is installed. Can be used as an alternative to
	 * checking {@code FabricLoader.getInstance().isModLoaded("jesse")}.
	 */
	default void onLoad() {}

	/**
	 * @param screen the current active screen
	 * @return whether inventory buttons should be hidden on the current screen.
	 */
	default boolean shouldHideInventoryButtons(Screen screen) {
		return false;
	}

	/**
	 * @param screen the current active screen
	 * @return a list of zones which contain content rendered by other mods, which should therefore hide the items in those areas
	 */
	default Collection<? extends ScreenRectangle> getExclusionZones(Screen screen) {
		return List.of();
	}
}
