package cj.netos.examples.helloworld.ecm;

import cj.studio.ecm.Assembly;
import cj.studio.ecm.CJSystem;
import cj.studio.ecm.IAssembly;
import cj.studio.ecm.adapter.IActuator;
import cj.studio.ecm.adapter.IAdaptable;

import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.security.MessageDigest;

public class HelloMain {

    public static void main(String[] args) throws Exception {
        if (args.length != 0 && args.length != 2) {
            throw new IllegalArgumentException("Expected a chip path and its SHA-256, or no arguments");
        }
        String defaultJar = "cj.netos.examples.helloworld.ecm.starter/outputs/"
                + "cj.netos.examples.helloworld.ecm-1.0.0.jar";
        Path chip = Paths.get(args.length == 0 ? defaultJar : args[0]).toRealPath();
        String expected = args.length == 2 ? args[1] : null;
        if (expected != null && !expected.equals(digest(chip))) {
            throw new IllegalArgumentException("Staged chip digest does not match");
        }
        IAssembly assembly = Assembly.loadAssembly(chip.toString());
        assembly.start();
        try {
            if (expected != null && !chip.equals(Paths.get(assembly.home(), assembly.fileName()).toRealPath())) {
                throw new IllegalStateException("Loaded assembly is not the staged chip");
            }
            IAdaptable activable = (IAdaptable) assembly.workbin().part("helloService");
            IActuator actuator = activable.getAdapter(IActuator.class);
            String ret = (String) actuator.exeCommand("hello", "Andrew");
            CJSystem.logging().info(ret);
            if (expected != null) {
                if (!expected.equals(digest(chip))) {
                    throw new IllegalStateException("Loaded chip changed during the call");
                }
                System.out.println("Verified staged chip SHA-256: " + expected);
            }
        } finally {
            assembly.stop();
        }
    }

    private static String digest(Path path) throws Exception {
        MessageDigest sha = MessageDigest.getInstance("SHA-256");
        try (InputStream in = Files.newInputStream(path)) {
            byte[] buffer = new byte[8192];
            for (int count; (count = in.read(buffer)) != -1;) {
                sha.update(buffer, 0, count);
            }
        }
        StringBuilder hex = new StringBuilder(64);
        for (byte value : sha.digest()) {
            hex.append(String.format("%02x", value & 0xff));
        }
        return hex.toString();
    }
}
