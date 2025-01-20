/*
 * 2016.0829
 * 作者：赵向彬
 * 说明：services是声明本jss要引用的服务
 * <![jss:{
		scope:'runtime',
		extends:'',
		isStronglyJss:false,
		filter:{
	 	}
	},
 	services:{
 	}
 ]>
 <![desc:{
	name:'Alice',
	obj:{
		name:''
		}
* }]>
 */

var String = Java.type('java.lang.String');
var StringUtil = Java.type('cj.ultimate.util.StringUtil');
var StringBuffer = Java.type('java.lang.StringBuffer');

exports.sayHello = function (name) {
    return 'Hello '+imports.head.desc.name+' and ' + name + '!';
}
