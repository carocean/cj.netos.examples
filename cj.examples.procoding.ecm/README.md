
## ECM Framework Development Manual

### Introduction
This manual provides a comprehensive guide to the ECM framework, covering its concept, advanced features, and detailed configuration and development practices. The document includes practical examples, key API explanations, and a step-by-step approach to leveraging the framework in modular and scalable projects.

---

### Table of Contents
1. [Overview](#overview)
2. [Advanced Features](#advanced-features)
3. [Configuration](#configuration)
4. [Key APIs](#key-apis)
5. [Examples and Implementation](#examples-and-implementation)
6. [Service Definition JSON Structure](#service-definition-json-structure)
7. [Service Definition XML Structure](#service-definition-xml-structure)

---

### Overview

The ECM (Enterprise Component Management) framework is a modular platform designed to support dynamic service discovery, cross-module integration, and a lightweight application structure. By enabling seamless interactions between components, ECM ensures flexibility, scalability, and maintainability in enterprise applications.

#### Key Benefits
- Modular Design: Separate concerns into distinct modules.
- Dynamic Service Discovery: Automatically locate and inject dependencies.
- Integration with JSS: Support for JavaScript Services (JSS) alongside Java.
- Lightweight Footprint: Optimized for enterprise-grade performance.

---

### Advanced Features

#### Comparison with Spring Framework
1. **Dynamic Modules**: Unlike Spring, ECM focuses on runtime assembly management, enabling dynamic loading and unloading of components.
2. **Service Discovery**: ECM’s external service referencing simplifies cross-module dependencies.
3. **JSS Support**: ECM provides a unique mechanism to integrate JavaScript services natively within Java applications, unlike Spring's focus on Java-only services.

---

### Configuration

#### Example `assembly.yaml`
```yaml
assemblyInfo:
  assemblyTitle: ProCoding-Chip1
  assemblyResource:
  assemblyDescription: Produced by CJ Studio, manufactured by the LNS platform
  assemblyConfiguration:
  assemblyCompany: CJ Studio
  assemblyProduct: cj.examples.procoding.ecm.chip1
  assemblyCopyright: Copyright 2011
  assemblyTrademark:
  assemblyCulture:
  guid: 94374B43-0153-450B-8B9A-D1550F3E245E
  assemblyVersion: 1.0.0.0
  assemblyFileVersion: 1.0.0.0
  assemblyIcon:
  assemblyDeveloperHome:
entryPoint:
  plugins:
    - name: myPlugin
      class: cj.examples.procoding.ecm.chip1.plugin.MyPlugin
      parameters:
        name: Andrew
  activators:
    - name: chipActivator
      class: cj.examples.procoding.ecm.chip1.ChipActivator
      parameters:
        name: Andrew
        age: "49"
global:
  default: zh_CN
  desc: If the system environment requires a language not supported by this chip, the chip can use the default language
serviceContainer:
  name: netContainer
  switchFilter: on
  monitors: cj.examples.procoding.ecm.chip1.ServiceContainerMonitor
  jss:
    - module: chipJSS
      package: cj.examples.procoding.ecm.chip1.jss
      unzip: true
      searchMode: link
      extName: .jss.js
  scans:
    - package: cj.examples.procoding.ecm.chip1.service
      extName: .class|.json|.xml
      exoterical: true
    - package: cj.examples.procoding.ecm.chip1.aop
      extName: .class|.json|.xml
      exoterical: true
    - package: cj.examples.procoding.ecm.chip1.extension
      extName: .class|.json|.xml
      exoterical: true
```

#### Key Configurations
- **Assembly Information**: Metadata about the module.
- **Entry Point**: Defines plugins and activators for module initialization.
- **Global Settings**: Configures defaults such as language and description.
- **Service Container**: Manages scans, filters, and JSS integration.

---

### Key APIs

#### 1. `@CjService`
Registers a class as a service in the ECM container.

#### 2. `@CjServiceRef`
Injects a dependency into a service by name or type.

#### 3. `@CjExotericalType`
Defines a type that can be implemented across assemblies.

#### 4. `Assembly.loadAssembly(String path)`
Loads an assembly dynamically at runtime.

---

### Examples and Implementation

#### Example: Service Integration
**Java Code:**
```java
@CjService(name = "simpleService1", isExoteric = true)
public class SimpleService1 {
    @CjServiceRef(refByName = "extensionService")
    Object extensionService;
}
```

**Explanation:**
- Declares `SimpleService1` as an open service.
- Dynamically injects `extensionService` from another module.

#### Example: JSS Integration
**JSS Code:**
```javascript
exports.sayHello = function (name) {
    return `Hello ${name}!`;
};
```

**Explanation:**
- Defines a JSS function that can be invoked from Java.
- Enables seamless Java and JavaScript collaboration.

#### Example: External Service Provider
**Java Code:**
```java
package cj.examples.procoding.ecm.servicepack;

import cj.studio.ecm.annotation.CjService;
/**
 * Demonstrates the mechanism of an external service provider package.
 * Users can place it under the `cj/refembeds` directory of their project and use it
 * just like referencing services from the local container.
 *
 * Note:
 * - The assembly using this package must add the package path (`cj.examples.procoding.ecm.servicepack`)
 *   to the service container's search path configuration in its assembly context.
 */
@CjService(name = "servicepack.myservice")
public class MyServicePack {
}
```

**Explanation:**
- Declares `MyServicePack` as a service in an external provider package.
- Ensures the service can be dynamically injected into other assemblies by adding the package path to the container's scans.

**Usage:**
```java
@CjServiceRef(refByName = "servicepack.myservice")
MyServicePack myServicePack;
```

**Configuration:**
In the `assembly.yaml` or `assembly.json` file:
```yaml
serviceContainer:
  scans:
    - package: "cj.examples.procoding.ecm.servicepack"
      extName: ".class|.json|.xml"
      exoterical: "true"
```

---

### Service Definition JSON Structure

#### Top-Level Structure
```json
{
  "serviceId": "string",
  "class": "fully.qualified.ClassName",
  "scope": "singleton|prototype",
  "constructor": "constructorName",
  "description": "string",
  "isExoteric": true,
  "properties": [
    {
      "name": "propertyName",
      "value": "propertyValue",
      "parser": "parserType",
      "refByName": "serviceName",
      "refByType": "fully.qualified.ClassName",
      "refByMethod": "methodName",
      "refByBridge": {
        "useBridge": "normal|forbidden",
        "joinpoint": {
          "aspects": "aspectName"
        }
      },
      "invertInjection": true,
      "serviceSite": true
    }
  ],
  "methods": [
    {
      "alias": "methodAlias",
      "bind": "methodName",
      "callMode": "both|async|sync",
      "argTypes": "paramType1,paramType2",
      "args": [
        {
          "value": "literalValue",
          "ref": "serviceId"
        }
      ],
      "result": {
        "byDefinitionId": "serviceId",
        "byDefinitionType": "fully.qualified.ClassName"
      }
    }
  ],
  "bridge": {
    "aspects": "aspectName",
    "isValid": true
  }
}
```

---

### Service Definition XML Structure

#### XML Structure
```xml
<service id="serviceId" class="fully.qualified.ClassName" scope="singleton|prototype" constructor="constructorName" isExoteric="true|false">
    <!-- Service Properties -->
    <property name="propertyName">
        <!-- Value Injection -->
        <value parser="parserType">propertyValue</value>

        <!-- Reference Injection -->
        <ref byName="serviceName" byType="fully.qualified.ClassName" byMethod="methodName" useBridge="normal|forbidden">
            <!-- Bridge Joinpoint -->
            <joinpoint aspects="aspectName"/>
        </ref>

        <!-- Reverse Injection -->
        <invertInjection isForce="true|false"/>

        <!-- Service Site Injection -->
        <serviceSite/>
    </property>

    <!-- Service Methods -->
    <method alias="methodAlias" bind="methodName" callMode="both|sync|async" argTypes="type1,type2">
        <!-- Method Arguments -->
        <arg ref="serviceId" value="argumentValue"/>
        
        <!-- Method Result -->
        <result byDefinitionId="serviceId" byDefinitionType="fully.qualified.ClassName"/>
    </method>

    <!-- Bridge Configuration -->
    <bridge aspects="aspectName" isValid="true"/>
</service>
```

---

### Best Practices
1. **Modular Design**: Keep modules small and focused.
2. **Dynamic Loading**: Leverage ECM’s runtime assembly management.
3. **Service Discovery**: Use `@CjServiceRef` to minimize hardcoded dependencies.
4. **Cross-Language Integration**: Utilize JSS for tasks requiring scripting flexibility.

---

### Conclusion
The ECM framework provides a robust platform for building modular, scalable, and dynamic enterprise applications. By following the principles and examples outlined in this manual, developers can maximize productivity and maintainability.
