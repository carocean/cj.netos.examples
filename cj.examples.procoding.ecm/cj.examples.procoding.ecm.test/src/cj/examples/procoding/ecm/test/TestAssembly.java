package cj.examples.procoding.ecm.test;

import cj.studio.ecm.*;
import cj.studio.ecm.adapter.IActuator;
import cj.studio.ecm.adapter.IAdaptable;
import org.junit.Test;

import java.io.File;
import java.util.List;

public class TestAssembly {
    static String chip1JarFile;
    static String chip2JarFile;

    static {
        chip1JarFile = new File(System.getProperty("user.dir")).getParent() + "/outputs/cj.examples.procoding.ecm.chip1-1.0.0.jar";
        chip2JarFile = new File(System.getProperty("user.dir")).getParent() + "/outputs/cj.examples.procoding.ecm.chip2-1.0.0.jar";
    }

    @Test
    public void testIOCByParentAssembly() {
        /**
         * Injecting a service from assembly2 into assembly1: JsonService,extensionService
         */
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

        Object obj = assembly2.workbin().part("simpleService1");
        CJSystem.logging().info(String.format("Demonstrating injecting a service from assembly2 into assembly1: JsonService '%s'", obj));
    }

    @Test
    public void testIOCByServiceProvider() {
        IAssembly assembly1 = Assembly.loadAssembly(chip1JarFile);
        assembly1.start();
        /*
         * Demonstrates referencing services provided by an external service provider within this assembly, such as externalService.
         */
        IAssembly assembly2 = Assembly.loadAssembly(chip2JarFile);
        /*
         * Since chip2 has services that depend on open types from chip1,
         * assembly2 must establish a dependency on chip1 before starting.
         */
        assembly2.dependency(assembly1);
        assembly2.parent(new IServiceProvider() {
            @Override
            public <T> ServiceCollection<T> getServices(Class<T> serviceClazz) {
                return null;
            }

            @Override
            public Object getService(String serviceId) {
                if ("externalService".equals(serviceId)) {
                    return new Object();
                }
                return null;
            }
        });
        assembly2.start();

        Object obj = assembly2.workbin().part("simpleService2");
        CJSystem.logging().info(String.format("Demonstrating the mechanism of services provided by an external service provider in an assembly: '%s'", obj));
    }

    @Test
    public void testSearchExoServiceInChip1() {
        /*
         * Demonstrates searching for services in chip2 that implement an extension point type from chip1.
         */
        IAssembly assembly1 = Assembly.loadAssembly(chip1JarFile);
        assembly1.start();

        IAssembly assembly2 = Assembly.loadAssembly(chip2JarFile);
        assembly2.dependency(assembly1);
        assembly2.start();

        IAdaptable adaptable = (IAdaptable) assembly1.workbin().part("testExtension");
        IActuator actuator = adaptable.getAdapter(IActuator.class);
        actuator.exeCommand("searchDownImplServices");
    }

    @Test
    public void testSearchExoServiceInChip1AndChip2() {
        /*
         * Demonstrates searching for services in chip2 that implement an extension point type from chip1.
         */
        IAssembly assembly1 = Assembly.loadAssembly(chip1JarFile);
        assembly1.start();

        IAssembly assembly2 = Assembly.loadAssembly(chip2JarFile);
        assembly2.dependency(assembly1);
        assembly2.start();

        List<Class<?>> classes = assembly1.workbin().exotericalType("myExotericalType");
        for (Class<?> clazz : classes) {
            // Retrieve all service instances implementing the external type myExotericalType in chip1
            ServiceCollection<?> collection = assembly1.workbin().part(clazz);
            for (Object object : collection) {
                CJSystem.logging().info(
                        String.format("Retrieved all service instances implementing the external type myExotericalType in chip1: '%s'", object)
                );
            }

            // Retrieve all service instances implementing the external type myExotericalType in chip2
            ServiceCollection<?> collection2 = assembly2.workbin().part(clazz);
            for (Object object : collection2) {
                CJSystem.logging().info(
                        String.format("Retrieved all service instances implementing the external type myExotericalType in chip2: '%s'", object)
                );
            }
        }
    }
}
