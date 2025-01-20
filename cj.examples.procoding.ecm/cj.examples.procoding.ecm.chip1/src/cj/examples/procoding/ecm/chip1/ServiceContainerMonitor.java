package cj.examples.procoding.ecm.chip1;

import cj.studio.ecm.CJSystem;
import cj.studio.ecm.IServiceSite;
import cj.studio.ecm.context.IServiceContainerMonitor;

/**
 * IServiceContainerMonitor is responsible for monitoring the service container refresh events in the chip.
 *
 * - Before the container refreshes, custom services can be added to the container via ServiceSite.
 * - After the refresh, these services can be released using onAfterRefresh.
 *
 * Usage:
 * The service monitor must be registered in the assembly context, specifically in the configuration file
 * (e.g., assemblies.json or assemblies.yaml) under the `serviceContainer.monitors` node.
 */
public class ServiceContainerMonitor implements IServiceContainerMonitor{

	@Override
	public void onBeforeRefresh(IServiceSite site) {
		CJSystem.logging().info("onBeforeRefresh");
	}

	@Override
	public void onAfterRefresh(IServiceSite site) {
		CJSystem.logging().info("onAfterRefresh");
	}

}
