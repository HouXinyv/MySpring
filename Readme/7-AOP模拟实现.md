# 介绍
AOP就是利用BeanPostProcessor实现的，返回代理对象

# 本节步骤
1. 上节写的MiaoBeanPostProcessor中的after方法，添加逻辑：
2. 如果是userService, 那就创建一个代理（类加载器，代理接口，invocationHandler）

# 关键
如何创建代理？
```java
Object proxyInstance = Proxy.newProxyInstance(MiaoBeanPostProcessor.class.getClassLoader(),
        bean.getClass().getInterfaces(),
        new InvocationHandler() {
            @Override
            public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
                System.out.println("代理逻辑");
                return method.invoke(bean,args);
            }
        });
```
1. 类加载器 ClassLoader  
它负责把代理类加载到 JVM 里。
2. 代理接口 interfaces  
JDK 动态代理只能代理接口，不能直接代理普通类。
3. InvocationHandler这个最关键。  
它的作用是：当你调用代理对象的方法时，真正执行什么逻辑，由它决定。
