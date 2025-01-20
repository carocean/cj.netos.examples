package cj.examples.procoding.ecm.chip1.service;

import cj.studio.ecm.annotation.CjService;
import cj.studio.ecm.annotation.CjServiceInvertInjection;
import cj.studio.ecm.annotation.CjServiceRef;
/**
 * Demonstrates the capability of reverse injection.
 * Injects the SimpleService6 service into SimpleService7 in reverse.
 *
 * <p><b>Note:</b> Reverse injection is primarily used to resolve the issue of circular dependencies
 * when two services reference each other.</p>
 */
@CjService(name = "simpleService6")
public class SimpleService6 {
    @CjServiceInvertInjection
    @CjServiceRef
    SimpleService7 simpleService7;
}
