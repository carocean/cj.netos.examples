package cj.examples.procoding.ecm.chip1.aop;

import cj.studio.ecm.annotation.CjJoinpoint;
import cj.studio.ecm.annotation.CjService;
import cj.studio.ecm.annotation.CjServiceRef;
import cj.studio.ecm.bridge.UseBridgeMode;

@CjService(name = "testAopService",isExoteric = true)
public class TestAopService {
    /*
     * Directly injects the service `simpleAOPService`, which contains aspects.
     * The referenced service applies all the aspects it has declared.
     */
    @CjServiceRef(refByName = "simpleAOPService")
    ISimpleService simpleAOPService;
    /*
     * @CjJoinpoint is used to specify private aspects referenced here.
     * It allows modifying the target service's aspect set by adding (+) or removing (-) aspects as needed.
     */
    @CjJoinpoint(aspects = "-yoursAspect")
    @CjServiceRef(refByName = "simpleAOPService", useBridge = UseBridgeMode.auto)
    ISimpleService simpleAOPService2;

    public String doSayHello(String name) {
        return simpleAOPService.sayHello(name);
    }
    public String doSayHello2(String name) {
        return simpleAOPService2.sayHello(name);
    }
}
