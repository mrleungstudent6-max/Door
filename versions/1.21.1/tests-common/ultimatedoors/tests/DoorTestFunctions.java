package ultimatedoors.tests;

import java.util.Collection;

import net.minecraft.gametest.framework.GameTestGenerator;
import net.minecraft.gametest.framework.TestFunction;

/** The mod loaders give this class to the game. */
public class DoorTestFunctions
{
	@GameTestGenerator
	public static Collection<TestFunction> tests()
	{
		return DoorTests.functions();
	}
}
