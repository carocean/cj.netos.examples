package cj.examples.procoding.ecm.chip1.service;

import cj.examples.procoding.ecm.chip1.ISimpleService2;
import cj.examples.procoding.ecm.chip1.MyAnnotation;
import cj.examples.procoding.ecm.chip1.service.json.JsonService;
import cj.examples.procoding.ecm.chip1.service.xml.XmlService;
import cj.studio.ecm.IServiceProvider;
import cj.studio.ecm.IServiceSite;
import cj.studio.ecm.ServiceCollection;
import cj.studio.ecm.annotation.CjService;
import cj.studio.ecm.annotation.CjServiceRef;
import cj.studio.ecm.annotation.CjServiceSite;

import java.util.Collection;
import java.util.List;

@CjService(name = "simpleService1", isExoteric = true)
public class SimpleService1 {
    @CjServiceRef
    ISimpleService2 simpleServiceInstance2;
    @CjServiceRef(refByName = "$.cj.examples.procoding.ecm.chip1.service.SimpleService2")
    ISimpleService2 simpleServiceInstance3;
    @CjServiceRef(refByType = ISimpleService2.class)
    ISimpleService2 simpleServiceInstance4;
    @CjServiceRef(refByName = "$.cj.examples.procoding.ecm.chip1.service.SimpleService2", refByMethod = "createSimpleService2")
    ISimpleService2 simpleServiceInstance5;
    @CjServiceRef(refByName = "$.cj.examples.procoding.ecm.chip1.service.SimpleService2", refByMethod = "singleSimpleService2")
    ISimpleService2 simpleServiceInstance6;
    @CjServiceRef
    SimpleService4 simpleServiceInstance7;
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
    @CjServiceSite
    IServiceSite site;

    public ISimpleService2 testCreateSimpleService2() {
        return SimpleService2.createSimpleService2();
    }

    public Object getAndSetRuntimeService() {
        site.addService("myRuntimeService", new Object[]{"Andrew", 29, "which country is he from?"});
        return site.getService("myRuntimeService");
    }

    public ServiceCollection<ISimpleService2> searchISimpleService2ByType() {
        return site.getServices(ISimpleService2.class);
    }
    public ServiceCollection<?> searchISimpleService2ByAnnotation() {
        return site.getServices(MyAnnotation.class);
    }


    public String getTextFromPlugin() {
       return (String) site.getService("myPlugin.text");
    }
}
