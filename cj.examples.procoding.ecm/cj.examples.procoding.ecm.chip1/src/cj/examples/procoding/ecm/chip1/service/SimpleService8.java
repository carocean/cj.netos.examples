package cj.examples.procoding.ecm.chip1.service;

import cj.studio.ecm.Scope;
import cj.studio.ecm.annotation.CjService;

/*
 * Declares a multiton (multi-instance) service.
 * Usage: scope = Scope.multiton
 */
@CjService(name = "simpleService8", scope = Scope.multiton)
public class SimpleService8 {
}