package com.miao.service;

import com.spring.BeanPostProcessor;
import com.spring.Component;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

// 这个东西是默认对所有bean都生效的，所以如果只想要针对某些bean要写对应if
@Component("miaoBeanPostProcessor")
public class MiaoBeanPostProcessor implements BeanPostProcessor {

    @Override
    public Object postProcessBeforeInitialization(Object bean, String beanName) {
        System.out.println("初始化前"+beanName);
        return bean;
    }

    @Override
    public Object postProcessAfterInitialization(Object bean, String beanName) {
        System.out.println("初始化后"+beanName);
        // 实际的spring中：判断切点
        if (beanName.equals("userServiceImpl")){
            Object proxyInstance = Proxy.newProxyInstance(MiaoBeanPostProcessor.class.getClassLoader(),
                    bean.getClass().getInterfaces(),
                    new InvocationHandler() {
                        @Override
                        public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
                            System.out.println("代理逻辑");
                            // 实际的spring中：判断切点
                            return method.invoke(bean,args);
                        }
                    });
            return proxyInstance;
        }
        return bean;
    }
}
