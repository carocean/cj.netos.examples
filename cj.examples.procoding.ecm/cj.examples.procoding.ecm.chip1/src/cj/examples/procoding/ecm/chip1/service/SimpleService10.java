package cj.examples.procoding.ecm.chip1.service;

import cj.examples.procoding.ecm.chip1.MyAnnotation;
import cj.studio.ecm.annotation.CjService;

/*
 * Demonstrates how to use a custom annotation (@MyAnnotation) to search for this service.
 */
@MyAnnotation
@CjService(name = "simpleService10")
public class SimpleService10 {
}