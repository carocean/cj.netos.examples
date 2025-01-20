package cj.examples.procoding.ecm.chip2;

import cj.examples.procoding.ecm.servicepack.MyServicePack;
import cj.studio.ecm.annotation.CjService;
import cj.studio.ecm.annotation.CjServiceRef;

@CjService(name = "simpleService3",isExoteric = true)
public class SimpleService3 {
    /*
     * Demonstrates how to use services from an external service provider package.
     *
     * Usage:
     * - Place the external service package in the `cj.refembeds` directory.
     * - Add the package path where the service type is declared in `assembly.json` or `assembly.yaml`.
     * - Specifically, add the path under the `serviceContainer.scans` section.
     */
    @CjServiceRef(refByName = "servicepack.myservice")
    MyServicePack myServicePack;
}
