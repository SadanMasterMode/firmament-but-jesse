package moe.nea.jesse.mixins.accessor;

import net.minecraft.client.gui.components.ChatComponent;
import net.minecraft.client.GuiMessage;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

import java.util.List;

@Mixin(ChatComponent.class)
public interface AccessorChatHud {
	@Accessor("allMessages")
	List<GuiMessage> getMessages_jesse();

	@Accessor("trimmedMessages")
	List<GuiMessage.Line> getVisibleMessages_jesse();

	@Accessor("chatScrollbarPos")
	int getScrolledLines_jesse();
}
