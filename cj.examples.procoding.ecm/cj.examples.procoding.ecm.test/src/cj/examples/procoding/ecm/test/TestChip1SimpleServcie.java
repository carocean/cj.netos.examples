package cj.examples.procoding.ecm.test;

import cj.studio.ecm.Assembly;
import cj.studio.ecm.CJSystem;
import cj.studio.ecm.IAssembly;
import cj.studio.ecm.ServiceCollection;
import cj.studio.ecm.adapter.IActuator;
import cj.studio.ecm.adapter.IAdaptable;
import cj.studio.ecm.adapter.IObjectSetter;
import org.junit.Test;

import java.io.File;

public class TestChip1SimpleServcie {
    static String chipJarFile;

    static {
        chipJarFile = new File(System.getProperty("user.dir")).getParent() + "/outputs/cj.examples.procoding.ecm.chip1-1.0.0.jar";
    }

    @Test
    public void testGetSimpleService1() {
     /*
    Run this test case and check the output of the actuator in the console,
    including:
    - Entry point activation events of the chip
    - Refresh events of the service container
*/
        IAssembly assembly = Assembly.loadAssembly(chipJarFile);
        assembly.start();
        IAdaptable adaptable = (IAdaptable) assembly.workbin().part("simpleService1");
        IObjectSetter objectSetter = adaptable.getAdapter(IObjectSetter.class);
        CJSystem.logging().info(String.format("Automatically injected simpleService2 object: %s", objectSetter.get("simpleServiceInstance2")));
        CJSystem.logging().info(String.format("simpleService2 object injected via refByName: %s", objectSetter.get("simpleServiceInstance3")));
        CJSystem.logging().info(String.format("simpleService2 object injected via refByType: %s", objectSetter.get("simpleServiceInstance4")));
        CJSystem.logging().info(String.format("New simpleService2 object injected via refByName and refByMethod: %s", objectSetter.get("simpleServiceInstance5")));
        CJSystem.logging().info(String.format("Singleton simpleService2 object injected via refByName and refByMethod: %s", objectSetter.get("simpleServiceInstance6")));
        CJSystem.logging().info(String.format("This is a service instance obtained using constructor injection. Note that the fields 'name' and 'age' have been injected with values: %s", objectSetter.get("simpleServiceInstance7")));
        CJSystem.logging().info(String.format("This is a service instance obtained using constructor injection. Note that the fields 'name' and 'age' have been injected with values: %s", objectSetter.get("simpleServiceInstance8")));
        CJSystem.logging().info(String.format("This is the primary service demonstrating the reverse injection functionality: %s", objectSetter.get("simpleServiceInstance9")));
        CJSystem.logging().info(String.format("This is the target service demonstrating the reverse injection functionality: %s", objectSetter.get("simpleServiceInstance10")));
        CJSystem.logging().info(String.format("Comparing two instances of the prototype service SimpleService8, true indicates they are different: %s", !objectSetter.get("simpleServiceInstance11").equals(objectSetter.get("simpleServiceInstance12"))));
        CJSystem.logging().info(String.format("Demonstrating value injection: %s", objectSetter.get("simpleServiceInstance13")));
        CJSystem.logging().info(String.format("This is a JSON-configured service: %s", objectSetter.get("jsonServiceInstance")));
        CJSystem.logging().info(String.format("This is a XML-configured service: %s", objectSetter.get("xmlServiceInstance")));

        assembly.stop();
    }

    @Test
    public void testCreateSimpleService2ByService1() {
        IAssembly assembly = Assembly.loadAssembly(chipJarFile);
        assembly.start();
        IAdaptable adaptable = (IAdaptable) assembly.workbin().part("simpleService1");
        IActuator actuator = adaptable.getAdapter(IActuator.class);
        Object service2 = actuator.exeCommand("testCreateSimpleService2");
        // Please set a breakpoint here to debug and check if the simpleService3 property in the service2 instance has been injected.
        CJSystem.logging().info(String.format("This is a service created by the factory method of service2 called within service1: %s", service2));
        assembly.stop();
    }

    @Test
    public void testGetAndSetRuntimeService() {
        IAssembly assembly = Assembly.loadAssembly(chipJarFile);
        assembly.start();
        IAdaptable adaptable = (IAdaptable) assembly.workbin().part("simpleService1");
        IActuator actuator = adaptable.getAdapter(IActuator.class);
        Object value = actuator.exeCommand("getAndSetRuntimeService");
        // Please set a breakpoint here to debug and check if the simpleService3 property in the service2 instance has been injected.
        CJSystem.logging().info(String.format("Demonstrating setting and retrieving a runtime service, here is the returned result: %s", value));
        assembly.stop();

    }
    @Test
    public void testGetTextFromPlugin() {
        IAssembly assembly = Assembly.loadAssembly(chipJarFile);
        assembly.start();
        IAdaptable adaptable = (IAdaptable) assembly.workbin().part("simpleService1");
        IActuator actuator = adaptable.getAdapter(IActuator.class);
        Object value = actuator.exeCommand("getTextFromPlugin");
        // Please set a breakpoint here to debug and check if the simpleService3 property in the service2 instance has been injected.
        CJSystem.logging().info(String.format("This is the value of the 'text' service provided by the plugin: %s", value));
        assembly.stop();

    }
    @Test
    public void testSearchISimpleService2ByType() {
        IAssembly assembly = Assembly.loadAssembly(chipJarFile);
        assembly.start();
        IAdaptable adaptable = (IAdaptable) assembly.workbin().part("simpleService1");
        IActuator actuator = adaptable.getAdapter(IActuator.class);
        ServiceCollection<?> value = (ServiceCollection<?>) actuator.exeCommand("searchISimpleService2ByType");
        // Please set a breakpoint here to debug and check if the simpleService3 property in the service2 instance has been injected.
        CJSystem.logging().info(String.format("Number of services found by type search: %s", value.size()));
        assembly.stop();

    }
    @Test
    public void testSearchISimpleService2ByAnnotation() {
        IAssembly assembly = Assembly.loadAssembly(chipJarFile);
        assembly.start();
        IAdaptable adaptable = (IAdaptable) assembly.workbin().part("simpleService1");
        IActuator actuator = adaptable.getAdapter(IActuator.class);
        ServiceCollection<?> value = (ServiceCollection<?>) actuator.exeCommand("searchISimpleService2ByAnnotation");
        // Please set a breakpoint here to debug and check if the simpleService3 property in the service2 instance has been injected.
        CJSystem.logging().info(String.format("Number of services found by annotation search: %s", value.size()));
        assembly.stop();

    }
}

