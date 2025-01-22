
# ECM Framework Developer's Manual

## Table of Contents

1. [Introduction](#introduction)
2. [Core Principles](#core-principles)
3. [Technical Features and Advantages](#technical-features-and-advantages)
   - 3.1 [Dynamic Module Loading and Unloading](#dynamic-module-loading-and-unloading)
   - 3.2 [Multi-language Support: Java and JSS](#multi-language-support-java-and-jss)
   - 3.3 [Open Service Interfaces and Cross-Module Collaboration](#open-service-interfaces-and-cross-module-collaboration)
   - 3.4 [Service Container and Plugin Extension](#service-container-and-plugin-extension)
4. [Detailed Code Analysis](#detailed-code-analysis)
   - 4.1 [Seamless Java-to-JSS Integration](#seamless-java-to-jss-integration)
   - 4.2 [Dynamic Dependency Injection and Service Management](#dynamic-dependency-injection-and-service-management)
   - 4.3 [Module Lifecycle Management](#module-lifecycle-management)
   - 4.4 [Plugins and Extension Mechanisms](#plugins-and-extension-mechanisms)
5. [Practical Scenarios and Best Practices](#practical-scenarios-and-best-practices)
   - 5.1 [Dynamic Business Logic Processing](#dynamic-business-logic-processing)
   - 5.2 [Cross-Module Dependency Management](#cross-module-dependency-management)
   - 5.3 [Rapid Prototyping and Validation](#rapid-prototyping-and-validation)
6. [Conclusion](#conclusion)

## Introduction

In modern software development, modularity, dynamicity, and multi-language support are core requirements. The ECM framework (Electronic Chip Model) provides a robust toolset to build efficient and flexible systems through its unique design principles and technical implementations. Whether managing dynamic modules, integrating multi-language support, or handling cross-module dependencies, ECM exhibits unparalleled technical advantages.

This manual is designed to guide you through the core features and practical applications of the ECM framework, helping you quickly master its capabilities for efficient development.

---

## Core Principles

1. **Electronic Chip Model**: The system is divided into independent functional modules (chips) to achieve low coupling and high reusability.
2. **Connection-Oriented Programming**: Emphasizes dynamic connections between modules, reducing the complexity of static dependencies.
3. **Dynamicity**: Supports runtime module loading, service discovery, and dependency injection to adapt to changing business requirements.

---

## Technical Features and Advantages

### 3.1 Dynamic Module Loading and Unloading

The ECM framework allows developers to dynamically load and unload modules at runtime without restarting the system.

**Code Example: Dynamic Module Loading**
```java
IAssembly assembly = Assembly.loadAssembly("path/to/module.jar");
assembly.start();
System.out.println("Module loaded successfully!");
assembly.stop();
```

**Advantages**:
- Supports hot updates, reducing downtime.
- Strong module isolation for easy testing and maintenance.

---

### 3.2 Multi-language Support: Java and JSS

JSS (JavaScript Service) enables developers to seamlessly use JavaScript to define and integrate services into Java projects.

**Java Call to JSS Service (Minimal Example)**
```java
@CjService(name = "javaService1", isExoteric = true)
public class JavaService1 {
    @CjServiceRef
    IJssService jssService;

    public String sayHello(String name) {
        return jssService.sayHello(name);
    }
}
```

**JSS Service Example**
```javascript
/*
 * 2016.0829
 * Author: Zhao Xiangbin
 *
 * Description: Demonstrates invoking another JSS service within a JSS service,
 * specifically calling the service named $.cj.jss.chipJSS.jssService2.
 * This JSS also implements the Java interface `cj.examples.procoding.ecm.chip1.IJssService`,
 * allowing this service to be used in Java through the `IJssService` interface.
 * <![jss:{
		scope:'runtime',
		extends:'cj.examples.procoding.ecm.chip1.IJssService',
		isStronglyJss:true,
		filter:{
	 	}
	},
	object:{
	 		name:"test..."
	},
 	services:{
        jssService:'$.cj.jss.chipJSS.jssService2',
        jsonService:'jsonService'
 	}
 ]>
 <![desc:{
	ttt:'',
	obj:{
		name:''
		}
* }]>
 */

var String = Java.type('java.lang.String');
var StringUtil = Java.type('cj.ultimate.util.StringUtil');
var StringBuffer = Java.type('java.lang.StringBuffer');
var CjSystem=Java.type('cj.studio.ecm.CJSystem');
exports.sayHello = function (name) {
   var jssService2 = imports.head.services.jssService;
   var jsonService=imports.head.services.jsonService;
   var text=jsonService.getText();
   CjSystem.logging().info("Referencing a Java service here to output the value of its 'text' property: " + text);
   return jssService2.sayHello(name);
}

```

**Advantages**:
- Simplified service injection with `@CjServiceRef`.
- JSS services can directly implement Java interfaces, ensuring type safety.
- No extra call logic needed, improving development efficiency.

---

### 3.3 Open Service Interfaces and Cross-Module Collaboration

The external type mechanism (`@CjExotericalType`) allows modules to share interfaces and achieve dynamic extension.

**External Type Definition Example**
```java
@CjExotericalType(typeName = "sharedType")
public interface SharedType {
    String process(String data);
}
```

**Module B: Implementing External Type**
```java
@CjService(name = "sharedService", isExoteric = true)
public class SharedService implements SharedType {
    @Override
    public String process(String data) {
        return "Processed: " + data;
    }
}
```

**Advantages**:
- Dynamic extension of module functions.
- Improved reusability and collaboration efficiency between modules.

---

### 3.4 Service Container and Plugin Extension

The plugin mechanism allows developers to easily add functional modules to the ECM framework.

**Plugin Example**
```java
@CjService(name = "myPlugin")
public class MyPlugin implements IChipPlugin {
    @Override
    public Object getService(String serviceId) {
        if ("textService".equals(serviceId)) {
            return "Plugin Text Service";
        }
        return null;
    }
}
```

**Advantages**:
- Plugin-based design facilitates functional extensions.
- Supports quick integration with external libraries and tools.

---

## Practical Scenarios and Best Practices

### 5.1 Dynamic Business Logic Processing

Use JSS services to quickly implement dynamic business rules, reducing development and testing costs.

### 5.2 Cross-Module Dependency Management

Leverage external types and dependency injection mechanisms for efficient module collaboration.

### 5.3 Rapid Prototyping and Validation

Combine dynamic module loading with JSS support to rapidly build MVPs (Minimum Viable Products).

---

## Conclusion

The ECM framework redefines enterprise application development through its modularity, dynamic capabilities, multi-language support, and plugin-based design. Whether building complex distributed systems or developing innovative products, ECM offers an exceptional solution.
