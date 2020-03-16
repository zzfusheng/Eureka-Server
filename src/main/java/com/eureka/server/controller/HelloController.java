package com.eureka.server.controller;


import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

//服务注册，服务注册中心会收到服务提供者发送的REST请求，存储成一个双层Map，第一层的key是服务名，第二层的key是具体服务的实例名

@RestController
public class HelloController {
    private final Logger logger = Logger.getLogger(getClass());

    @Autowired
    private DiscoveryClient client;

    @RequestMapping(value = "/hello",method = RequestMethod.GET)
    public String index(){
        ServiceInstance instance= client.getLocalServiceInstance();
        logger.info("/Hello,host:"+instance.getHost()+",service_id:"+instance.getServiceId());
        return "Hello Word!";
    }
}
