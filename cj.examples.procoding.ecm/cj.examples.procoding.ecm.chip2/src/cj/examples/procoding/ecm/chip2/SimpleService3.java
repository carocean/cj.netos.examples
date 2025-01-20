package cj.examples.procoding.ecm.chip2;

import cj.examples.procoding.ecm.servicepack.MyServicePack;
import cj.studio.ecm.annotation.CjService;
import cj.studio.ecm.annotation.CjServiceRef;

@CjService(name = "simpleService3",isExoteric = true)
public class SimpleService3 {
    @CjServiceRef(refByName = "servicepack.myservice")
    MyServicePack myServicePack;
}
