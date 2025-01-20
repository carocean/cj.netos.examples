package cj.examples.procoding.ecm.chip1.aop;

import cj.studio.ecm.CJSystem;
import cj.studio.ecm.annotation.CjService;
import cj.studio.ecm.bridge.IAspect;
import cj.studio.ecm.bridge.ICutpoint;
/*
 * Declares an aspect that adds logging before and after the execution of methods
 * in the services that use this aspect.
 */
@CjService(name = "myAspect")
public class MyAspect implements IAspect {
    @Override
    public Object cut(Object bridge, Object[] args, ICutpoint point) throws Throwable {
        if (point.getMethodName().equals("sayHello")) {
            CJSystem.logging().info(getClass(),"myAspect:Before Hello!");
            Object obj = point.cut(bridge, args);
            CJSystem.logging().info(getClass(),"myAspect:After Hello!");
            return obj;
        }
        return point.cut(bridge, args);
    }

    @Override
    public Class<?>[] getCutInterfaces() {
        /*
         * Adds a specified interface to the service types that use this aspect.
         */
        return new Class[]{ISimpleService.class};
    }

    @Override
    public void observe(Object service) {
        CJSystem.logging().info(getClass(),"myAspect observe: " + service);
    }
}
