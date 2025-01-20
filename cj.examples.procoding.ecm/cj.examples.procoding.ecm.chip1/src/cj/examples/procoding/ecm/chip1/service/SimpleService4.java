package cj.examples.procoding.ecm.chip1.service;

import cj.studio.ecm.annotation.CjMethod;
import cj.studio.ecm.annotation.CjMethodArg;
import cj.studio.ecm.annotation.CjService;

/*
 * Demonstrates how to write a service with a constructor.
 * Usage: Specify which constructor to use for service creation in the type annotation.
 */
@CjService(constructor = "simpleService4")
public class SimpleService4 {
    String name;
    int age;

    /*
     * Assigns an alias to the method so that @CjService can specify which constructor is used to create the service.
     * Parameters can be preset in the constructor using @CjMethodArg.
     */
    @CjMethod(alias = "simpleService4")
    public SimpleService4(@CjMethodArg("Alice") String name, @CjMethodArg("22") int age) {
        this.name = name;
        this.age = age;
    }

    /*
     * Demonstrates the implementation of a static factory method for the service.
     */
    @CjMethod
    public static SimpleService4 factory(@CjMethodArg("Andrew") String name, @CjMethodArg("40") int age) {
        return new SimpleService4(name, age);
    }
}