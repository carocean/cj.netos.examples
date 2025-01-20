package cj.examples.procoding.ecm.chip1.aop;

import cj.studio.ecm.annotation.CjBridge;
import cj.studio.ecm.annotation.CjService;
@CjBridge(aspects = "myAspect+yoursAspect")
@CjService(name = "simpleAOPService")
public class SimpleAOPService {

    public String sayHello(String name) {
        return String.format("Hello, %s!", name);
    }
}
