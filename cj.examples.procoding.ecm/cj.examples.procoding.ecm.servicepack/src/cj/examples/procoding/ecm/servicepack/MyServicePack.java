package cj.examples.procoding.ecm.servicepack;

import cj.studio.ecm.annotation.CjService;
/**
 * Demonstrates the mechanism of an external service provider package.
 * Users can place it under the `cj/refembeds` directory of their project and use it
 * just like referencing services from the local container.
 *
 * Note:
 * - The assembly using this package must add the package path (`cj.examples.procoding.ecm.servicepack`)
 *   to the service container's search path configuration in its assembly context.
 */
@CjService(name = "servicepack.myservice")
public class MyServicePack {
}
