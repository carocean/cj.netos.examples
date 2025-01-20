package cj.examples.procoding.ecm.chip1.aop;

import cj.studio.ecm.CJSystem;
import cj.studio.ecm.annotation.CjService;
import cj.studio.ecm.bridge.IAspect;
import cj.studio.ecm.bridge.ICutpoint;
/*
 * Declares an aspect that adds logging before and after method calls
 * in the services that use this aspect.
 */
@CjService(name = "yoursAspect")
public class YoursAspect implements IAspect {
    @Override
    public Object cut(Object bridge, Object[] args, ICutpoint point) throws Throwable {
        if (point.getMethodName().equals("sayHello")) {
            CJSystem.logging().info(getClass(),"yoursAspect:Before Hello!");
            Object obj = point.cut(bridge, args);
            CJSystem.logging().info(getClass(),"yoursAspect:After Hello!");
            return obj;
        }
        return point.cut(bridge, args);
    }

    @Override
    public Class<?>[] getCutInterfaces() {
        return new Class[0];
    }

    @Override
    public void observe(Object service) {
        CJSystem.logging().info(getClass(),"yoursAspect observe: " + service);
    }
}
