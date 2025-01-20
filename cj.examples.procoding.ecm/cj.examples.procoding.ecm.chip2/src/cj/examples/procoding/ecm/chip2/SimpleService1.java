package cj.examples.procoding.ecm.chip2;

import cj.studio.ecm.annotation.CjService;
import cj.studio.ecm.annotation.CjServiceRef;

/**
 * Demonstrates the mechanism for referencing services from a parent assembly.
 *
 * Note:
 * - Services within an assembly are closed by default and are only available for internal use within the assembly.
 * - If a child assembly needs to reference a service from the parent assembly, the service in the parent assembly must be declared as an open service.
 */
@CjService(name = "simpleService1",isExoteric = true)
public class SimpleService1 {
    @CjServiceRef(refByName = "extensionService")
    Object extensionService;
    @CjServiceRef(refByName = "jsonService")
    Object jsonService;
}
