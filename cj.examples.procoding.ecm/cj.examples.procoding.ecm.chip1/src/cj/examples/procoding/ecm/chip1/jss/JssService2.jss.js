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