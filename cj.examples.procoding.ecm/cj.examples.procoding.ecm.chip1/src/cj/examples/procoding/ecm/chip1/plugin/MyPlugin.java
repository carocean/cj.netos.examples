package cj.examples.procoding.ecm.chip1.plugin;

import cj.studio.ecm.IAssemblyContext;
import cj.studio.ecm.IChipPlugin;
import cj.studio.ecm.context.IElement;
/*
 * Plugins are used to extend the services of an assembly, providing additional capabilities such as MyBatis, MongoDB, Elasticsearch, etc.
 * For example, this case provides a text service.
 */
public class MyPlugin implements IChipPlugin {
	
	@Override
	public Object getService(String serviceId) {
		if("text".equals(serviceId)) {
			return "Andrew";
		}
		return null;
	}

	@Override
	public void load(IAssemblyContext ctx, IElement args) {
		// TODO Auto-generated method stub
		System.out.println("------MyPlugin_load");
	}

	@Override
	public void unload() {
		// TODO Auto-generated method stub
		System.out.println("------MyPlugin_unload");
	}

}
