package cj.examples.procoding.ecm.chip1.service;

import cj.examples.procoding.ecm.chip1.IJavaService2;
import cj.studio.ecm.annotation.CjService;

@CjService(name = "javaService2")
public class JavaService2 implements IJavaService2 {
    @Override
    public String hello(String name) {
        return "javaService2 Hello " + name;
    }
}
