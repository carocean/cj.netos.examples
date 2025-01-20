package cj.examples.procoding.ecm.chip1.service.xml;

import cj.examples.procoding.ecm.chip1.service.SimpleService8;

/*
 * Demonstrates how to declare a service using XML configuration.
 *
 * Usage:
 * - By default, the type name must match the XML configuration file name, and they must reside in the same directory.
 * - To customize the location, you need to explicitly specify the fully qualified type name in the XML configuration file.
 */
public class XmlService {
    String text;
    SimpleService8 simpleService8;
}