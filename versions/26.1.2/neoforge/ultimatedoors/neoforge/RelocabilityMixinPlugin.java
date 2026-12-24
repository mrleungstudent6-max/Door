package ultimatedoors.neoforge;

import java.util.List;
import java.util.Set;

import org.objectweb.asm.tree.ClassNode;
import org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;

/** Only for the versions of NeoForge which have BlockRelocability. */
public class RelocabilityMixinPlugin implements IMixinConfigPlugin
{
	private boolean exists;

	@Override
	public void onLoad(String mixinPackage)
	{
		//doesn't load the class
		exists = getClass().getClassLoader().getResource("net/neoforged/neoforge/common/util/BlockRelocability.class") != null;
	}

	@Override
	public String getRefMapperConfig()
	{
		return null;
	}

	@Override
	public boolean shouldApplyMixin(String targetClassName, String mixinClassName)
	{
		return exists;
	}

	@Override
	public void acceptTargets(Set<String> myTargets, Set<String> otherTargets)
	{}

	@Override
	public List<String> getMixins()
	{
		return null;
	}

	@Override
	public void preApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo)
	{}

	@Override
	public void postApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo)
	{}
}
