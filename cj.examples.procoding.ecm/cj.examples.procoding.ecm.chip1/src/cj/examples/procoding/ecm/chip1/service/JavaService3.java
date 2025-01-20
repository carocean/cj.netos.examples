package cj.examples.procoding.ecm.chip1.service;

import cj.examples.procoding.ecm.chip1.IJavaService2;
import cj.studio.ecm.annotation.CjService;
import cj.studio.ecm.annotation.CjServiceRef;

@CjService(name = "javaService3",isExoteric = true)
public class JavaService3 {
    @CjServiceRef(refByName = "javaService2")
    IJavaService2 javaService2;
    public String sayHello(String name) {
        return javaService2.hello(name);
    }
}
