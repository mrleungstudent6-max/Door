package ultimatedoors.fabric.mixin;

import java.util.LinkedHashSet;
import java.util.Set;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;

import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.repository.PackRepository;
import net.minecraft.server.packs.repository.RepositorySource;
import net.minecraft.server.packs.repository.ServerPacksSource;
import ultimatedoors.platform.Platform;

/** Fabric only knows the packs which are in the files of the mods : ours are generated. */
@Mixin(PackRepository.class)
public class PackRepositoryMixin
{
	@ModifyExpressionValue(method = "discoverAvailable", at = @At(value = "FIELD", target = "Lnet/minecraft/server/packs/repository/PackRepository;sources:Ljava/util/Set;"))
	private Set<RepositorySource> ultimatedoors$addGeneratedPacks(Set<RepositorySource> sources)
	{
		PackType type = sources.stream().anyMatch(ServerPacksSource.class::isInstance) ? PackType.SERVER_DATA : PackType.CLIENT_RESOURCES;
		Set<RepositorySource> all = new LinkedHashSet<>(sources);
		for (Platform.PackEntry pack : Platform.PACKS)
		{
			if (pack.type() == type)
				all.add(pack.source());
		}
		return all;
	}
}
