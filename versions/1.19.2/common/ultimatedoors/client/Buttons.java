package ultimatedoors.client;

import net.minecraft.client.gui.components.Button;
import net.minecraft.network.chat.Component;

/**
 * Makes buttons as the later versions of the game do.
 */
public record Buttons(Component text, Button.OnPress press, int x, int y, int width, int height)
{
	public static Buttons builder(Component text, Button.OnPress press)
	{
		return new Buttons(text, press, 0, 0, 150, 20);
	}

	public Buttons bounds(int x, int y, int width, int height)
	{
		return new Buttons(text, press, x, y, width, height);
	}

	public Button build()
	{
		return new Button(x, y, width, height, text, press);
	}
}
