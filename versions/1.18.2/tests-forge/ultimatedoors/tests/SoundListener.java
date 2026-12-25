package ultimatedoors.tests;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.phys.Vec3;

/** The mixins are in another package. */
public class SoundListener
{
	public static void onSound(Vec3 position, SoundEvent sound)
	{
		DoorTests.onSound(position, sound);
	}
}
