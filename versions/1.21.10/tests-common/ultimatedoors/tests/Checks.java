package ultimatedoors.tests;

import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.network.chat.Component;

/** The tests needed components as messages. */
final class Checks
{
	static void assertTrue(GameTestHelper helper, boolean value, String message)
	{
		helper.assertTrue(value, Component.literal(message));
	}

	static void assertFalse(GameTestHelper helper, boolean value, String message)
	{
		helper.assertFalse(value, Component.literal(message));
	}

	static <T> void assertValueEqual(GameTestHelper helper, T value, T expected, String message)
	{
		helper.assertValueEqual(value, expected, Component.literal(message));
	}

	static void fail(GameTestHelper helper, String message)
	{
		helper.fail(Component.literal(message));
	}

	private Checks()
	{}
}
