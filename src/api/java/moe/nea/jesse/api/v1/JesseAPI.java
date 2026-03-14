package moe.nea.jesse.api.v1;

import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.Nullable;

import java.util.List;
import java.util.Optional;

/**
 * Methods you can call to get information about jesses current state.
 */
@ApiStatus.NonExtendable
public abstract class JesseAPI {
	private static @Nullable JesseAPI INSTANCE;

	/**
	 * @return the canonical instance of the {@link JesseAPI}.
	 */
	public static JesseAPI getInstance() {
		if (INSTANCE != null)
			return INSTANCE;
		try {
			return INSTANCE = (JesseAPI) Class.forName("moe.nea.jesse.impl.v1.JesseAPIImpl")
				.getField("INSTANCE")
				.get(null);
		} catch (IllegalAccessException | NoSuchFieldException | ClassCastException e) {
			throw new RuntimeException("Jesse API implementation class found, but could not load api instance.", e);
		} catch (ClassNotFoundException e) {
			throw new RuntimeException("Could not find Jesse API, check FabricLoader.getInstance().isModLoaded(\"jesse\") first.");
		}
	}

	/**
	 * @return list-view of registered extensions
	 */
	public abstract List<? extends JesseExtension> getExtensions();

	/**
	 * Obtain a reference to the currently hovered item widget, which may be either in the item list or placed in a UI.
	 * This widget may or may not also be present in the Widgets on the current screen.
	 *
	 * @return the currently hovered jesse item widget.
	 */
	public abstract Optional<JesseItemWidget> getHoveredItemWidget();
}
