package cj.examples.procoding.ecm.chip1.service;

import cj.examples.procoding.ecm.chip1.IJavaService2;
import cj.examples.procoding.ecm.chip1.IJssService;
import cj.studio.ecm.annotation.CjService;
import cj.studio.ecm.annotation.CjServiceRef;

/**
 * Demonstrates referencing a JSS service in a Java service (using a strong interface type).
 */
@CjService(name = "javaService1", isExoteric = true)
public class JavaService1 {
    //or @CjServiceRef(refByName="$.cj.jss.chipJSS.jssService")
    @CjServiceRef
    IJssService jssService;
    @CjServiceRef(refByName = "javaService2")
    IJavaService2 javaService2;

    public String sayHello(String name) {
        return jssService.sayHello(name);
    }


}
