package com.miao.service;

import com.spring.BeanPostProcessor;
import com.spring.Component;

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
        return bean;
    }
}
