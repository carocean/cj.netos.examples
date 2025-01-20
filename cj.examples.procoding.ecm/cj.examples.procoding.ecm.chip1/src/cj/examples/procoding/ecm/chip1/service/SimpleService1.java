package cj.examples.procoding.ecm.chip1.service;

import cj.examples.procoding.ecm.chip1.ISimpleService2;
import cj.examples.procoding.ecm.chip1.MyAnnotation;
import cj.examples.procoding.ecm.chip1.service.json.JsonService;
import cj.examples.procoding.ecm.chip1.service.xml.XmlService;
import cj.studio.ecm.IServiceSite;
import cj.studio.ecm.ServiceCollection;
import cj.studio.ecm.annotation.CjService;
import cj.studio.ecm.annotation.CjServiceRef;
import cj.studio.ecm.annotation.CjServiceSite;

@CjService(name = "simpleService1", isExoteric = true)
public class SimpleService1 {
    /*
     * Automatically injects the service by searching for an implementation by type and setting it.
     */
    @CjServiceRef
    ISimpleService2 simpleServiceInstance2;
    /*
     * Injects a service by name. If the service name is not explicitly specified during declaration,
     * it defaults to the format "$.fully.qualified.ClassName".
     */
    @CjServiceRef(refByName = "$.cj.examples.procoding.ecm.chip1.service.SimpleService2")
    ISimpleService2 simpleServiceInstance3;
    /*
     * Injects a service by type only. Works the same as automatic service injection.
     */
    @CjServiceRef(refByType = ISimpleService2.class)
    ISimpleService2 simpleServiceInstance4;
    /*
     * Injects a new service using the service's specified service method.
     */
    @CjServiceRef(refByName = "$.cj.examples.procoding.ecm.chip1.service.SimpleService2", refByMethod = "createSimpleService2")
    ISimpleService2 simpleServiceInstance5;
    /*
     * Injects a singleton service using the service's specified service method.
     */
    @CjServiceRef(refByName = "$.cj.examples.procoding.ecm.chip1.service.SimpleService2", refByMethod = "singleSimpleService2")
    ISimpleService2 simpleServiceInstance6;
    /**
     * Automatically injects the service.
     */
    @CjServiceRef
    SimpleService4 simpleServiceInstance7;
    /*
     * Injects a service via the service's factory method.
     */
    @CjServiceRef(refByName = "$.cj.examples.procoding.ecm.chip1.service.SimpleService4", refByMethod = "factory")
    SimpleService4 simpleServiceInstance8;
    @CjServiceRef
    SimpleService6 simpleServiceInstance9;
    @CjServiceRef
    SimpleService7 simpleServiceInstance10;
    @CjServiceRef
    SimpleService8 simpleServiceInstance11;
    @CjServiceRef
    SimpleService8 simpleServiceInstance12;
    @CjServiceRef
    SimpleService9 simpleServiceInstance13;
    @CjServiceRef
    JsonService jsonServiceInstance;
    @CjServiceRef
    XmlService xmlServiceInstance;
    /**
     * Injects the service site.
     */
    @CjServiceSite
    IServiceSite site;
    /*
     * Retrieves a service through the service's static method.
     */
    public ISimpleService2 testCreateSimpleService2() {
        return SimpleService2.createSimpleService2();
    }
    /*
     * Demonstrates runtime services. You can add your service anywhere in the code and access it from the service site.
     */
    public Object getAndSetRuntimeService() {
        site.addService("myRuntimeService", new Object[]{"Andrew", 29, "which country is he from?"});
        return site.getService("myRuntimeService");
    }

    /**
     * Retrieves service instances of a specified type from the service site.
     * @return
     */
    public ServiceCollection<ISimpleService2> searchISimpleService2ByType() {
        return site.getServices(ISimpleService2.class);
    }

    /**
     * Demonstrates retrieving services through annotations.
     * @return
     */
    public ServiceCollection<?> searchISimpleService2ByAnnotation() {
        return site.getServices(MyAnnotation.class);
    }

    /*
     * Demonstrates retrieving services from a plugin.
     * The plugin name "myPlugin" is configured in assembly.json or assembly.yaml.
     * To retrieve services from a plugin, use the format "pluginName.serviceName".
     * Note: Plugins extend the assembly's capabilities. In the ECM system, plugins are implemented for
     * functionalities such as MyBatis, MongoDB, Redis, Elasticsearch, etc. Select the plugin based on the required capability.
     */
    public String getTextFromPlugin() {
        return (String) site.getService("myPlugin.text");
    }
}