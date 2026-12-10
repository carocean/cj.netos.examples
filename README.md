
# ECM Technology System Overview

## Quick Navigation
- [Offline Java-to-JSS Hello World (v1.0.1)](cj.netos.examples.helloworld.ecm/README.md#offline-java-to-jss-smoke-test-v101)
- [ECM Framework Documentation](https://github.com/carocean/cj.netos.examples/blob/main/cj.netos.examples.helloworld.ecm/README.md)
- [Gateway Web Application Documentation](https://github.com/carocean/cj.netos.examples/blob/main/cj.netos.examples.helloworld.website/README.md)
- [Openports Application Documentation](https://github.com/carocean/cj.netos.examples/blob/main/README.md)
- [ECM Framework Developer's Manual](https://github.com/carocean/cj.netos.examples/blob/main/cj.examples.procoding.ecm/README.md)
- [SON Data Structure for Service Definition](https://github.com/carocean/cj.netos.examples/blob/main/cj.examples.procoding.ecm/ServiceDefinition_JSON_Structure.md)
- [XML Data Structure for Service Definition](https://github.com/carocean/cj.netos.examples/blob/main/cj.examples.procoding.ecm/ServiceDefinition_XML_Structure.md)

## Table of Contents
1. [Introduction](#introduction)
2. [Core Advantages of ECM Technology System](#core-advantages-of-ecm-technology-system)
   - [1. Simplified Service Development](#1-simplified-service-development)
   - [2. Automated Service Governance](#2-automated-service-governance)
   - [3. Efficient Development and Deployment](#3-efficient-development-and-deployment)
   - [4. Flexible Microservice Composition and Expansion](#4-flexible-microservice-composition-and-expansion)
   - [5. JSS Services: The Advantage of Cross-Platform Development](#5-jss-services-the-advantage-of-cross-platform-development)
   - [6. Efficient Web Application Development and Openports Integration](#6-efficient-web-application-development-and-openports-integration)
3. [How ECM Works](#how-ecm-works)
   - [Gateway Web Application Example](#gateway-web-application-example)
   - [Gateway Openports Application Example](#gateway-openports-application-example)
4. [Advanced Features of ECM](#advanced-features-of-ecm)
   - [1. Event-Driven Architecture](#1-event-driven-architecture)
   - [2. High Scalability and Flexibility](#2-high-scalability-and-flexibility)
   - [3. Seamless Distributed Component Integration](#3-seamless-distributed-component-integration)
5. [ECM vs. Traditional Microservices Frameworks](#ecm-vs-traditional-microservices-frameworks)
   - [Comparison with Spring Frameworks](#comparison-with-spring-frameworks)
   - [Comparison with Traditional Microservices](#comparison-with-traditional-microservices)
6. [Gateway Web Application Development with Java and JSS](#gateway-web-application-development-with-java-and-jss)
   - [Key Highlights](#key-highlights)
   - [Key Components and Examples](#key-components-and-examples)
   - [Workflow Integration with JSS and Java](#workflow-integration-with-jss-and-java)
   - [Advantages of Combining JSS and Java](#advantages-of-combining-jss-and-java)
7. [Openports Application Setup Guide](#openports-application-setup-guide)
   - [Development Environment](#development-environment)
   - [Running the Example](#running-the-example)
   - [Developing Openports Applications](#developing-openports-applications)
8. [Conclusion](#conclusion)

---

## Introduction

With the increasing complexity of traditional microservices frameworks, the **ECM (Electronic Chip Model)** technology system provides a streamlined and efficient approach to developing, managing, and scaling microservices. ECM simplifies service governance, reduces configuration complexity, and supports modular, dynamic expansion, making it ideal for modern software development.

---

## Core Advantages of ECM Technology System

### 1. Simplified Service Development
ECM employs annotation-driven development and minimal configurations. By declaring service interfaces and implementations using simple annotations, the system automates service registration, routing, and invocation management, significantly improving development efficiency.

```java
@CjService(name = "/hello")
public class HelloService {
    public String sayHello() {
        return "Hello, ECM!";
    }
}
```

### 2. Automated Service Governance
ECM offers built-in service governance, including **registration, discovery, routing, and load balancing**, all managed automatically by the system. Developers can focus on business logic without worrying about service lifecycle management.

### 3. Efficient Development and Deployment
ECM reduces middleware integration and configuration, enabling faster development, testing, and deployment compared to traditional frameworks. Developers can quickly roll out services and applications with minimal effort.

### 4. Flexible Microservice Composition and Expansion
ECM supports modular and independent microservice components. Each service can be deployed, scaled, or replaced without affecting other components, ensuring high maintainability and flexibility.

### 5. JSS Services: The Advantage of Cross-Platform Development
ECM integrates **JavaScript Service (JSS)**, allowing developers to write services in JavaScript alongside Java services. This cross-language capability enhances flexibility, supports heterogeneous platform integration, and accelerates development.
JssService1.jss.js
```js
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
JssService.jss.js
```js
/*
 * Description:
 * Demonstrates how to use JSS to intercept a Java service.
 *
 * To intercept a Java service, specify the service name in `filter.pattern` under the `head` section.
 * When the specified Java service is requested, a proxy service object will be returned.
 *
 * Any method calls on this proxy object will be routed to the method specified in `filter.interrupter`.
 *
 * **Author:** Andrew
 * <![jss:{
		scope:'runtime',
		extends:'',
		filter:{
			invalid:'false',
			pattern:'javaService2',
			interrupter:'doFilter'
	 	}
 	},
 	anyObject:{
 		name:"anyValue"
 	}
 ]>
 <![desc:{
	ttt:'2323',
	obj:{
		name:'09skdkdk'
		}
* }]>
*/

print('---------------');
print('module_name:' + imports.module_name);
print('module_home:' + imports.module_home);
print('module_ext:' + imports.module_extName);
print('module_pack:' + imports.module_package);
print('module_unzip:' + imports.module_unzip);
print('module_type:' + imports.module_type);
print('head jss scope:' + imports.head.jss.scope);
print('head anyObject name:' + imports.head.anyObject.name);
print('location:' + imports.locaction);
print('source:' + imports.source);
print('selectKey1:' + imports.selectKey1);
print('selectKey2:' + imports.selectKey2);
print('this is jss chip site ' + chip.site());
var info = chip.info();
print(info.id);
print(info.name);
print(info.version);
print(info.getProperty('home.dir'));
print('-----------------end.')
exports.doFilter = function (proxy, method, args) {
    print('-------This is the method in JSS that intercepts the Java service: ' + method);
    return  method.invoke(proxy, args);
}

```


JssService2.jss.js
```js
/*
 * 2016.0829
 * Author: Andrew
 *
 * Description:
 * Demonstrates the use of the `head` section in JSS, where the `head` node can be extended arbitrarily.
 *
 * <![jss:{
 *      scope: 'runtime',
 *      extends: '',
 *      isStronglyJss: false,
 *      filter: {
 *      }
 *  },
 *  services: {
 *  }
 * ]>
 * <![desc:{
 *      name: 'Alice',
 *      obj: {
 *          name: ''
 *      }
 * }]>
 */

var String = Java.type('java.lang.String');
var StringUtil = Java.type('cj.ultimate.util.StringUtil');
var StringBuffer = Java.type('java.lang.StringBuffer');

exports.sayHello = function (name) {
    return 'Hello ' + imports.head.desc.name + ' and ' + name + '!';
}
```

#### Advantages of JSS Services
- **Cross-Platform**: Run JavaScript across platforms, ideal for front-end and back-end collaboration.
- **Rapid Development**: Simplifies service creation and testing.
- **Flexible Integration**: Enables seamless interaction with Java services.

### 6. Efficient Web Application Development and Openports Integration
ECM’s Gateway allows decoupling web applications from back-end services. **Openports** provides efficient API exposure, simplifying communication with other systems.

---

...

## Openports Application Setup Guide

```java
package cj.netos.examples.helloworld.openports;

import cj.studio.openport.AccessTokenIn;
import cj.studio.openport.annotations.CjOpenport;
import cj.studio.openport.annotations.CjOpenportParameter;
import cj.studio.openport.annotations.CjOpenports;
/*
 * This interface declares open ports with the following specifications:
 * - The interface must be declared as an open port: @CjOpenports
 * - Interface methods must be declared using @CjOpenport.
 *
 * Notes:
 * 1. The @CjOpenports annotation is required to mark the interface for open port functionality.
 * 2. Each method within the interface must use the @CjOpenport annotation to expose its API endpoints.
 * 3. The above declarations will be visible on the /portsapi/ page and can be used for testing purposes.
 * 4. Ensure proper API documentation for each exposed method for better usability and integration.
 * 5. It is recommended to declare the ports interface in a separate project and implement it in the main program (program). This is because callers of the ports API, who want to use strong typing for invocation, need to include this JAR package.
 */
@CjOpenports(usage = "This is an example of an Openports")
public interface IHelloworldPorts {
    @CjOpenport(usage = "How can I get the name you typed in via the parameter name?",tokenIn = AccessTokenIn.nope)
    String helloworld(@CjOpenportParameter(usage = "the name" ,name = "name") String name);
}

```
Impl an Openports

```java
package cj.netos.examples.helloworld.xxx.openports.port;

import cj.netos.examples.helloworld.openports.IHelloworldPorts;
import cj.studio.ecm.annotation.CjService;
/*
 * To implement an open port, simply declare it as a regular service. The service name will be used as the access URL for the API.
 * You can choose to use the ".ports" extension, omit the extension altogether, or use the ".service" extension — all options are valid.
 */
@CjService(name = "/helloworld.ports")
public class HelloworldPorts implements IHelloworldPorts {
    @Override
    public String helloworld(String name) {
        return String.format("Hello %s!", name);
    }
}

```



[Local build and explicit publication configuration](docs/LOCAL-BUILD-AND-PUBLISH.md)

[Version history](CHANGELOG.md)
