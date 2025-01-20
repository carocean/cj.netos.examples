/*
 * Description:
 * Demonstrates the usage of `extends` to implement a type that can be retrieved in Java
 * via the service provider's `.getServices(type)` method. This allows Java code to
 * indirectly invoke JSS implementations through an interface.
 *
 * **Important Notes for Using `extends`:**
 * 1. The JSS must implement the methods of the specified interface, and these methods must
 *    be exported in the format: `exports.method = function`.
 *    - If the `extends` interface methods are not correctly implemented, the return value will be `null`.
 * 2. Refer to the usage example in the `RefJssService` class for details.
 *
 * **Additional Notes:**
 * - **`isStronglyJss`:** When set to `true`, the JSS service uses a strong JSS type object,
 *   requiring an `extends` interface to be specified. This is especially useful when referencing
 *   JSS services via injection. By default, the type is weak, returning a `ScriptObjectMirror` type.
 * - **`filter`:** To use this, you must enable the filter mode in `assembly.json`. It intercepts
 *   Java service methods, enabling JSS to act as a proxy for Java services.
 *   - Example filter: `cj.studio.ecm.net.web.IHttpFilter`.
 *
 * **Known Issues:**
 * - **Java 8 Nashorn Defect (Post JDK 8u65):**
 *   - The defect affects the visibility of bindings, such as the `imports` scope in a JSS service.
 *   - The `imports` object can be printed outside of functions but throws an "undefined" error
 *     when accessed within a function (e.g., `exports.test = function() { ... }`).
 *   - This issue relates to `ScriptContext.ENGINE_SCOPE`.
 *   - StackOverflow discussion:
 *     [Java 8 passing a function through bindings](http://stackoverflow.com/questions/37611959/java-8-passing-a-function-through-bindings).
 *   - Affected versions include JDK 8u95 and 8u102, but it works correctly in 8u65.
 *
 * **Author:** [Your Name]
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
