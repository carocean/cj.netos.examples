package cj.examples.procoding.ecm.test;

import cj.studio.ecm.Assembly;
import cj.studio.ecm.CJSystem;
import cj.studio.ecm.IAssembly;
import cj.studio.ecm.adapter.*;
import org.junit.Test;

import java.io.File;

/*
 * Explore how ECM framework enables seamless collaboration between Java and JSS,
 * including injecting JSS services into Java services, referencing Java services in JSS,
 * and intercepting Java methods using JSS.
 *
 * Additionally, experience the elegant structure of JSS, which surpasses even Node.js in design.
 * Unlike Node.js, when a JSS service in Java encounters an error, the process does not crash;
 * it simply outputs the exception, behaving like any other Java exception.
 */
public class TestJssService {
    static String chip1JarFile;
    static String chip2JarFile;

    static {
        chip1JarFile = new File(System.getProperty("user.dir")).getParent() + "/outputs/cj.examples.procoding.ecm.chip1-1.0.0.jar";
        chip2JarFile = new File(System.getProperty("user.dir")).getParent() + "/outputs/cj.examples.procoding.ecm.chip2-1.0.0.jar";
    }

    @Test
    public void testSayHello() {
        IAssembly assembly1 = Assembly.loadAssembly(chip1JarFile);
        assembly1.start();
        IAdaptable adaptable = (IAdaptable) assembly1.workbin().part("javaService1");
        IActuator actuator = adaptable.getAdapter(IActuator.class);
        String v = (String) actuator.exeCommand("sayHello", "Andrew");
        CJSystem.logging().info(String.format("This is the return result of invoking a JSS service in Java: '%s'", v));
        assembly1.stop();
    }

    @Test
    public void testSayHello2() {
        IAssembly assembly1 = Assembly.loadAssembly(chip1JarFile);
        assembly1.start();
        IAdaptable adaptable = (IAdaptable) assembly1.workbin().part("javaService3");
        IActuator actuator = adaptable.getAdapter(IActuator.class);
        String v = (String) actuator.exeCommand("sayHello", "Andrew");
        CJSystem.logging().info(String.format("This is the result returned from calling the JavaService2.hello method: '%s'", v));
        assembly1.stop();
    }
}
