package cj.examples.procoding.ecm.chip1.service;

import cj.studio.ecm.annotation.CjPropertyValue;
import cj.studio.ecm.annotation.CjService;

import java.util.List;

@CjService(name = "simpleService9")
public class SimpleService9 {
    @CjPropertyValue(value = "['$.simpleService3','$.simpleService6']", parser = "cj.jsonList")
    List<?> services;

}
