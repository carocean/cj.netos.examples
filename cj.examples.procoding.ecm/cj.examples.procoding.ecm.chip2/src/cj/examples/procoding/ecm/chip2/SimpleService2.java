package cj.examples.procoding.ecm.chip2;

import cj.studio.ecm.annotation.CjService;
import cj.studio.ecm.annotation.CjServiceRef;

/**
 * Demonstrates referencing services provided by an external service provider within this assembly, such as externalService.
 */
@CjService(name = "simpleService2",isExoteric = true)
public class SimpleService2 {
    @CjServiceRef(refByName = "externalService")
    Object externalService;
}
