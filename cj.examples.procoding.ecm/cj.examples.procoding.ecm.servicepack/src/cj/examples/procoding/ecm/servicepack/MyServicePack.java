package cj.examples.procoding.ecm.servicepack;

import cj.studio.ecm.annotation.CjService;

/**
 * 演示外部服务提供包的机制，使用方要将之放到其项目下的：cj/refembeds目录下即可像引用本容器服务一样使用。
 */
@CjService(name = "servicepack.myservice")
public class MyServicePack {
}
