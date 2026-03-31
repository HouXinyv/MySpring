package com.spring;

import com.miao.AppConfig;

import java.io.File;
import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class MiaoApplicationContext {
    private Class config; // 改名 shift+f6
    // 单例池
    private ConcurrentHashMap<String, Object> singletonPool = new ConcurrentHashMap<>();
    // 创建类的信息，避免每次重新解析
    private ConcurrentHashMap<String, BeanDefinition> beanDefinitionMap = new ConcurrentHashMap<>();
    // 创建BeanPostProcessor的实现类的对象列表
    private ArrayList<BeanPostProcessor> beanPostProcessorList = new ArrayList<>();

    public MiaoApplicationContext(Class configClass){
        this.config = configClass;
        scan(); // 扫描，解析类到BeanDefinition

        // 创建bean
        for(Map.Entry<String, BeanDefinition> entry : beanDefinitionMap.entrySet()){
            String beanName = entry.getKey();
            BeanDefinition beanDefinition = beanDefinitionMap.get(beanName);
            if (beanDefinition.getScope().equals("singleton")){
                Object bean = createBean(beanDefinition,beanName);
                singletonPool.put(beanName,bean);
            }
        }
    }

    public Object createBean(BeanDefinition beanDefinition, String beanName){
        Class clazz = beanDefinition.getClazz();
        Object o = null;
        try {
            o = clazz.getDeclaredConstructor().newInstance();
            for(Field field: clazz.getDeclaredFields()){
                if (field.isAnnotationPresent(Autowired.class)){
                    field.setAccessible(true);
                    Object bean = getBean(field.getName());
                    field.set(o,bean);
                }
            }
            if (o instanceof BeanNameAware){
                ((BeanNameAware) o).setBeanName(beanName);
            }
            for (BeanPostProcessor beanPostProcessor : beanPostProcessorList) {
                o = beanPostProcessor.postProcessBeforeInitialization(o, beanName); //对o进行额外的加工，可能不是同一个对象
            }
            // 初始化
            if (o instanceof InitializingBean){
                ((InitializingBean) o).afterPropertiesSet();
            }
            for (BeanPostProcessor beanPostProcessor : beanPostProcessorList) {
                o = beanPostProcessor.postProcessAfterInitialization(o, beanName); //对o进行额外的加工，可能不是同一个对象
            }

        } catch (InstantiationException e) {
            throw new RuntimeException(e);
        } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
        } catch (InvocationTargetException e) {
            throw new RuntimeException(e);
        } catch (NoSuchMethodException e) {
            throw new RuntimeException(e);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return o;
    }

    private void scan() {
        // 获得扫描路径
        ComponentScan declaredAnnotation = (ComponentScan) config.getDeclaredAnnotation(ComponentScan.class);
        String path = declaredAnnotation.value();
//        System.out.println(path);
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
//                    System.out.println(className);
                    try {
                        Class<?> clazz = classLoader.loadClass(className);// 这个参数要写全类名
                        if (clazz.isAnnotationPresent(Component.class)){
                            // 表示当前这个类是一个Bean
                            // 解析类，判断当前bean是单例还是prototype
                            if (BeanPostProcessor.class.isAssignableFrom(clazz)){
                                BeanPostProcessor instance = (BeanPostProcessor) clazz.getDeclaredConstructor().newInstance();
                                beanPostProcessorList.add(instance);
                            }

                            Component componentAnnotation = clazz.getDeclaredAnnotation(Component.class);
                            String beanName = componentAnnotation.value();
                            // 创建解析类, 并保存解析结果
                            BeanDefinition beanDefinition = new BeanDefinition();
                            beanDefinition.setClazz(clazz);
                            if (clazz.isAnnotationPresent(Scope.class)){
                                Scope scopeAnnotation = clazz.getDeclaredAnnotation(Scope.class);
                                String scopeValue = scopeAnnotation.value();
                                beanDefinition.setScope(scopeValue);
                            }
                            else{
                                beanDefinition.setScope("singleton");
                            }
                            beanDefinitionMap.put(beanName,beanDefinition);


                        }
                    } catch (ClassNotFoundException e) {
                        throw new RuntimeException(e);
                    } catch (InvocationTargetException e) {
                        throw new RuntimeException(e);
                    } catch (InstantiationException e) {
                        throw new RuntimeException(e);
                    } catch (IllegalAccessException e) {
                        throw new RuntimeException(e);
                    } catch (NoSuchMethodException e) {
                        throw new RuntimeException(e);
                    }
                }
            }
        }
    }

    public Object getBean(String beanName){
        if (beanDefinitionMap.containsKey(beanName)){
            BeanDefinition beanDefinition = beanDefinitionMap.get(beanName);
            if (beanDefinition.getScope().equals("singleton")){
                Object o = singletonPool.get(beanName);
                return o;
            }else{
                // 创建bean对象
                Object o = createBean(beanDefinition,beanName);
                return o;
            }
        }else{
            throw new NullPointerException();
        }
    }
}
// 新建一个类, 选中文件夹后 alt ins