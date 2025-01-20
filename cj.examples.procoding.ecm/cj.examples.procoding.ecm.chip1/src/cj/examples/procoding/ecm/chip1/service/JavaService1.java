package cj.examples.procoding.ecm.chip1.service;

import cj.examples.procoding.ecm.chip1.IJssService;
import cj.studio.ecm.annotation.CjService;
import cj.studio.ecm.annotation.CjServiceRef;

/**
 * Demonstrates referencing a JSS service in a Java service (using a strong interface type).
 */
@CjService(name = "javaService1", isExoteric = true)
public class JavaService1 {
    /*
     * The JSS can be referenced either by name or by type.
     */
    //or @CjServiceRef(refByName="$.cj.jss.chipJSS.jssService")
    @CjServiceRef
    IJssService jssService;

    public String sayHello(String name) {
        return jssService.sayHello(name);
    }

}
