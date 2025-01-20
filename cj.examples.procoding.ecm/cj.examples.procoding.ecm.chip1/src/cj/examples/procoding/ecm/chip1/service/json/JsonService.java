package cj.examples.procoding.ecm.chip1.service.json;

import cj.examples.procoding.ecm.chip1.service.SimpleService8;

/*
 * Demonstrates how to declare a JSON service.
 *
 * Usage:
 * - Typically, the JSON declaration file is placed in the same directory as its corresponding Java class,
 *   and they share the same name (case-sensitive).
 * - Alternatively, JSON files can be grouped in a single directory, but in that case, the `class` attribute
 *   must specify the fully qualified class name in the JSON configuration:
 *   `"class": "xx.xx.YourClass"`.
 */
public class JsonService {
    String text;
    SimpleService8 simpleService8;

    public String getText() {
        return text;
    }
}