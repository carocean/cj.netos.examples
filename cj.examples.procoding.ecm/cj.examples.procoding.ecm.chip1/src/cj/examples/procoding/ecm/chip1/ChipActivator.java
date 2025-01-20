package cj.examples.procoding.ecm.chip1;

import cj.studio.ecm.CJSystem;
import cj.studio.ecm.IEntryPointActivator;
import cj.studio.ecm.IServiceSite;
import cj.studio.ecm.context.IElement;

/**
 * The entry-point activator is used to monitor the startup and shutdown events of an assembly.
 * Services within the container can be accessed through the `activate` and `inactivate` methods by utilizing the `site`.
 * <p>
 * The `activate` method's `args` parameter is used to receive arguments configured for this activator
 * in the assembly context configuration files: `assemblies.json` or `assemblies.yaml`.
 * <p>
 * Note: The entry-point activator must be configured in the `entryPoint.activators` section of `assemblies.json`
 * or `assemblies.yaml`. Multiple entry-point activators are supported.
 */
public class ChipActivator implements IEntryPointActivator {
    @Override
    public void activate(IServiceSite site, IElement args) {
        CJSystem.logging().info("Activated Chip Service");
        CJSystem.logging().info(String.format("Activated Chip Service Args: %s", args));
    }

    @Override
    public void inactivate(IServiceSite site) {
        CJSystem.logging().info("Deactivating Chip Service");
    }
}
