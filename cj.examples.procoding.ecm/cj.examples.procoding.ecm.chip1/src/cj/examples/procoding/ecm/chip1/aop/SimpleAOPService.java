package cj.examples.procoding.ecm.chip1.aop;

import cj.studio.ecm.annotation.CjBridge;
import cj.studio.ecm.annotation.CjService;
/*
 * Demonstrates the use of a bridge.
 * A bridge is used to specify aspects, and the aspect set supports operations with `+` and `-` signs.
 * The `-` sign is used to exclude aspects from the set.
 */
@CjBridge(aspects = "myAspect+yoursAspect")
@CjService(name = "simpleAOPService")
public class SimpleAOPService {

    public String sayHello(String name) {
        return String.format("Hello, %s!", name);
    }
}
