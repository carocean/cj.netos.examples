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
