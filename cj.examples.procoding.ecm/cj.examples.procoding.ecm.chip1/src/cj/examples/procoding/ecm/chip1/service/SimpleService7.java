package cj.examples.procoding.ecm.chip1.service;

import cj.studio.ecm.IServiceSetter;
import cj.studio.ecm.annotation.CjService;

/**
 * Demonstrates the capability of reverse injection.
 * This is the target service for reverse injection.
 *
 * <p>In the reverse target service, the {@code IServiceSetter} interface must be implemented.</p>
 *
 * <p>If this class serves as a reverse target for multiple services,
 * specific services can be excluded as needed using the {@code serviceId}.</p>
 */
@CjService(name = "simpleService7")
public class SimpleService7 implements IServiceSetter {

    SimpleService6 simpleService6;

    @Override
    public void setService(String serviceId, Object service) {
        if (!"simpleService6".equals(serviceId)) {
            return;
        }
        simpleService6 = (SimpleService6) service;
    }
}
