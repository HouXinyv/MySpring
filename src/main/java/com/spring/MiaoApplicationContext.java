package com.spring;

import com.miao.AppConfig;

import java.lang.annotation.Annotation;

public class MiaoApplicationContext {
    private Class config; // 改名 shift+f6

    public MiaoApplicationContext(Class configClass){
        this.config = configClass;
    }

    public Object getBean(String beanName){
        return null;
    }
}
// 新建一个类, 选中文件夹后 alt ins