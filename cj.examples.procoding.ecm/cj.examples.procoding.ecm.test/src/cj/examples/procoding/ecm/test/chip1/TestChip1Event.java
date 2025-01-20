package cj.examples.procoding.ecm.test.chip1;

import cj.studio.ecm.Assembly;
import cj.studio.ecm.IAssembly;
import org.junit.Test;

import java.io.File;

public class TestChip1Event {
    static String chipJarFile;

    static {
        chipJarFile =new File(System.getProperty("user.dir")).getParent() + "/outputs/cj.examples.procoding.ecm.chip1-1.0.0.jar";
    }

    @Test
    public void testChip1Event() {
     /*
    Run this test case and check the output of the actuator in the console,
    including:
    - Entry point activation events of the chip
    - Refresh events of the service container
*/
        IAssembly assembly = Assembly.loadAssembly(chipJarFile);
        assembly.start();
        assembly.stop();
    }
}
