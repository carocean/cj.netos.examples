package cj.examples.procoding.ecm.test;

import cj.studio.ecm.Assembly;
import cj.studio.ecm.CJSystem;
import cj.studio.ecm.IAssembly;
import org.junit.Test;

import java.io.File;

public class TestExternalServicePack {
    static String chip1JarFile;
    static String chip2JarFile;

    static {
        chip1JarFile = new File(System.getProperty("user.dir")).getParent() + "/outputs/cj.examples.procoding.ecm.chip1-1.0.0.jar";
        chip2JarFile = new File(System.getProperty("user.dir")).getParent() + "/outputs/cj.examples.procoding.ecm.chip2-1.0.0.jar";
    }

    @Test
    public void testGetServicePack() {
        IAssembly assembly1 = Assembly.loadAssembly(chip1JarFile);
        assembly1.start();

        IAssembly assembly2 = Assembly.loadAssembly(chip2JarFile);
        /*
         * Since MyExotericalOnChip2Service in chip2 depends on the open type IMyExotericalType from chip1,
         * it will fail to find the type unless assembly2 explicitly specifies a dependency on assembly1
         * using assembly2.dependency(assembly1).
         *
         * This means that if chip2 is launched independently, the type will not be found. It must depend on chip1.
         *
         * Therefore, if there is no type dependency on chip1, directly using services from the parent chip1 is fine.
         */
        assembly2.dependency(assembly1);
        assembly2.parent(assembly1);
        assembly2.start();

        Object obj = assembly2.workbin().part("simpleService3");
        CJSystem.logging().info(String.format("Demonstrating the use of an external service provider package. The property 'myServicePack' of this object references the external service: '%s'", obj));
    }
}
