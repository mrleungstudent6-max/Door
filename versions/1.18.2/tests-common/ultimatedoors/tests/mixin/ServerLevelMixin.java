package ultimatedoors.tests.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import ultimatedoors.tests.SoundListener;

@Mixin(ServerLevel.class)
public class ServerLevelMixin
{
	@Inject(method = "playSound(Lnet/minecraft/world/entity/player/Player;DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V", at = @At("HEAD"))
	private void ultimatedoors_tests$onSound(Player except, double x, double y, double z, SoundEvent sound, SoundSource source, float volume, float pitch, CallbackInfo info)
	{
		SoundListener.onSound(new Vec3(x, y, z), sound);
	}
}
