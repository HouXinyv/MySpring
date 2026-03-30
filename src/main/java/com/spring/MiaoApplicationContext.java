package com.spring;

import com.miao.AppConfig;

import java.io.File;
import java.lang.annotation.Annotation;
import java.net.URL;

public class MiaoApplicationContext {
    private Class config; // 改名 shift+f6

    public MiaoApplicationContext(Class configClass){
        this.config = configClass;
        // 获得扫描路径
        ComponentScan declaredAnnotation = (ComponentScan) config.getDeclaredAnnotation(ComponentScan.class);
        String path = declaredAnnotation.value();
        System.out.println(path);
        path = path.replace(".","/");
        // 扫描
        // Bootstrap Ext App类加载器 jre/lib  jre/ext/lib  classpath--当前应用的路径
        ClassLoader classLoader = MiaoApplicationContext.class.getClassLoader();
        URL resource = classLoader.getResource(path);
        File file = new File(resource.getFile());
        if (file.isDirectory()){
            File[] files = file.listFiles();
            for (File f:files){
                String absolutePath = f.getAbsolutePath();
                if (absolutePath.endsWith(".class")){
                    String className = absolutePath.substring(absolutePath.indexOf("com"), absolutePath.indexOf(".class"));
                    className = className.replace("\\",".");
                    System.out.println(className);
                    try {
                        Class<?> clazz = classLoader.loadClass(className);// 这个参数要写全类名
                        if (clazz.isAnnotationPresent(Component.class)){
                            //..
                        }
                    } catch (ClassNotFoundException e) {
                        throw new RuntimeException(e);
                    }
                }
            }
        }
    }

    public Object getBean(String beanName){
        return null;
    }
}
// 新建一个类, 选中文件夹后 alt ins