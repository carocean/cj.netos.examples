package cj.examples.procoding.ecm.chip1.extension;

import cj.studio.ecm.CJSystem;
import cj.studio.ecm.IExotericServiceFinder;
import cj.studio.ecm.IServiceProvider;
import cj.studio.ecm.ServiceCollection;
import cj.studio.ecm.annotation.CjService;
import cj.studio.ecm.annotation.CjServiceSite;

@CjService(name = "testExtension", isExoteric = true)
public class TestExtension {
    @CjServiceSite
    IServiceProvider site;

    public void searchDownImplServices() {
        /*
         * For services implementing open types, why can't they automatically reference open services in the parent assembly
         * via service properties like child assemblies do?
         *
         * This is because the external type mechanism is a type extension mechanism.
         * The parent assembly loads first, and at this time, the child assembly has not been loaded yet.
         * As a result, the service implementations in the child assembly do not exist during the parent assembly's initialization.
         *
         * Therefore, the only way to access these services is through an active lookup mechanism.
         */
        IExotericServiceFinder finder = (IExotericServiceFinder) site.getService("$.exoteric.service.finder");
        ServiceCollection<IMyExotericalType> col = finder.getExotericServices(IMyExotericalType.class);
        for (IMyExotericalType exo : col) {
            String value = exo.test("Andrew");
            CJSystem.logging().info(
                    getClass(),
                    String.format("This is the execution result of the service implemented in chip2 for the type declared in chip1: %s, result: %s", exo, value)
            );
        }
    }
}
