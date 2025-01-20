package cj.examples.procoding.ecm.chip1.service;

import cj.studio.ecm.annotation.CjPropertyValue;
import cj.studio.ecm.annotation.CjService;

import java.util.List;

/*
 * Demonstrates using the @CjPropertyValue annotation to inject values into a service.
 *
 * Usage:
 * Different parsers have their own value injection rules. Supported parsers include:
 *  - `cj.propfile`: References properties configured in `assembly.properties`.
 *  - `cj.jsonList`: Elements can use `$.xxx` to reference a service named `xxx`.
 *  - `cj.jsonMap`: Elements can use `$.xxx` to reference a service named `xxx`.
 *  - `cj.basic`: When injecting values via JSON or XML, code snippets can be injected using the format `${new Object}`.
 *  - Custom parsers: See `IValueParser` or `ValueParser`.
 *    Custom parser names should match the name specified in the `@CjService(name="")` declaration.
 */
@CjService(name = "simpleService9")
public class SimpleService9 {
    @CjPropertyValue(value = "['$.simpleService3','$.simpleService6']", parser = "cj.jsonList")
    List<?> services;
}