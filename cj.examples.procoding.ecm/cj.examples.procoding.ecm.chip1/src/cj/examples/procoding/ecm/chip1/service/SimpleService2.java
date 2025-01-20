package cj.examples.procoding.ecm.chip1.service;

import cj.examples.procoding.ecm.chip1.ISimpleService2;
import cj.studio.ecm.annotation.CjMethod;
import cj.studio.ecm.annotation.CjService;
import cj.studio.ecm.annotation.CjServiceRef;

@CjService
public class SimpleService2 implements ISimpleService2 {
    @CjServiceRef(refByName = "simpleService3")
    SimpleService3 simpleService3;

    /*
     * Demonstrates the declaration and implementation of a static service method.
     * This method returns a new service instance.
     * Note: When the return type is uncertain, it must be explicitly specified.
     */
    @CjMethod(returnDefinitionType = "cj.examples.procoding.ecm.chip1.service.SimpleService2")
    public static ISimpleService2 createSimpleService2() {
        return new SimpleService2();
    }

    /*
     * Demonstrates the declaration and implementation of a service method,
     * which returns the instance it belongs to.
     */
    @CjMethod
    public ISimpleService2 singleSimpleService2() {
        return this;
    }
}