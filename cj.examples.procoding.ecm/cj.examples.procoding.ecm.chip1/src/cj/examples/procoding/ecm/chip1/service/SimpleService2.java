package cj.examples.procoding.ecm.chip1.service;

import cj.examples.procoding.ecm.chip1.ISimpleService2;
import cj.studio.ecm.annotation.CjMethod;
import cj.studio.ecm.annotation.CjService;
import cj.studio.ecm.annotation.CjServiceRef;

@CjService
public class SimpleService2 implements ISimpleService2 {
    @CjServiceRef(refByName = "simpleService3")
    SimpleService3 simpleService3;

    @CjMethod(returnDefinitionType = "cj.examples.procoding.ecm.chip1.service.SimpleService2")
    public static ISimpleService2 createSimpleService2() {
        return new SimpleService2();
    }

    @CjMethod
    public ISimpleService2 singleSimpleService2() {
        return this;
    }
}
