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
