package cj.examples.procoding.ecm.chip1.service;

import cj.studio.ecm.annotation.CjMethod;
import cj.studio.ecm.annotation.CjMethodArg;
import cj.studio.ecm.annotation.CjService;

@CjService(constructor = "simpleService4")
public class SimpleService4 {
    String name;
    int age;

    @CjMethod(alias = "simpleService4")
    public SimpleService4(@CjMethodArg("Alice") String name, @CjMethodArg("22") int age) {
        this.name = name;
        this.age = age;
    }

    @CjMethod
    public static SimpleService4 factory(@CjMethodArg("Andrew") String name, @CjMethodArg("40") int age) {
        return new SimpleService4(name, age);
    }
}
