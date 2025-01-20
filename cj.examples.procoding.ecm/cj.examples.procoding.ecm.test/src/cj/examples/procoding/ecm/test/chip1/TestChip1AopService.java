package cj.examples.procoding.ecm.test.chip1;

import cj.studio.ecm.Assembly;
import cj.studio.ecm.CJSystem;
import cj.studio.ecm.IAssembly;
import cj.studio.ecm.adapter.IActuator;
import cj.studio.ecm.adapter.IAdaptable;
import cj.studio.ecm.adapter.IObjectSetter;
import org.junit.Test;

import java.io.File;

public class TestChip1AopService {
    static String chipJarFile;

    static {
        chipJarFile = new File(System.getProperty("user.dir")).getParent() + "/outputs/cj.examples.procoding.ecm.chip1-1.0.0.jar";
    }

    @Test
    public void testAopServiceSayHello() {
        IAssembly assembly = Assembly.loadAssembly(chipJarFile);
        assembly.start();
        IAdaptable adaptable = (IAdaptable) assembly.workbin().part("testAopService");
        IObjectSetter objectSetter = adaptable.getAdapter(IObjectSetter.class);
        CJSystem.logging().info(String.format("Inspecting the instance of the service SimpleService that declared aspects: %s", objectSetter.get("simpleAOPService")));
        IActuator actuator = adaptable.getAdapter(IActuator.class);
        Object ret = actuator.exeCommand("doSayHello","Andrew");
        CJSystem.logging().info(String.format("doSayHello Returning '%s'", ret));
        assembly.stop();
    }
    @Test
    public void testAopServiceSayHello2() {
        IAssembly assembly = Assembly.loadAssembly(chipJarFile);
        assembly.start();
        IAdaptable adaptable = (IAdaptable) assembly.workbin().part("testAopService");
        IObjectSetter objectSetter = adaptable.getAdapter(IObjectSetter.class);
        CJSystem.logging().info(String.format("Inspecting the instance of the service SimpleService that declared aspects: %s", objectSetter.get("simpleAOPService2")));
        IActuator actuator = adaptable.getAdapter(IActuator.class);
        Object ret = actuator.exeCommand("doSayHello2","Andrew");
        CJSystem.logging().info(String.format("doSayHello Returning '%s'", ret));
        assembly.stop();
    }
}
