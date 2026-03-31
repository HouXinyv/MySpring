# 介绍
BeanPostProcessor 是 Spring 里的 Bean 后置处理器。  
它的作用是：在 Spring 容器创建 Bean 的过程中，对 Bean 做“加工、增强、替换”。  
你可以把它理解成：  
Spring 在 bean 初始化前后，留给框架和开发者的两个“拦截点”。  

# 本节步骤
1. spring包下创建该接口BeanPostProcessor及其相关方法
2. miao包下 写一个该接口的实现类MiaoBeanPostProcessor，并实现相关方法。并将这个类标注为@component
3. 然后我们要在MiaoApplicationContext中添加相关逻辑，因为我们可能不只一个实现类
4. **所以创建一个ArrayList存储所有的BeanPostProcessor实现类**
5. 然后扫描bean的时候，如果是实现类，就创建bean并添加到ArrayList中(必须在扫描时候执行，这样才能保证比其他类先实例化)
6. 然后实现其他类的时候,在对应时间点，遍历ArrayList获取当中的对象，调用对应的方法

# 流程梳理
## 初始化ApplicationContext
1. 获得配置中的扫描路径
2. 扫描：扫描路径-->class文件路径-->包名-->类加载器加载  
-->**如果是BeanPostProcessor实现实例，创建，存入beanPostProcessorList**
-->解析单例/多例，保存解析结果到beanDefinitionMap
3. 遍历beanDefinitionMap，根据解析结果，单例-->创建bean-->保存到singletonPool; 多例-->不创建

## 创建bean
不考虑是单例还是多例，判断单例多例属于别人的职责
1. 创建实例
2. 获得实例属性：如果有自动注入的，通过getbean获得（这里存在一个bug:可能所需要的bean还没有创建）
3. BeanNameAware的实现实例的话，调用相关的方法 setBeanName
**4. 初始化前，遍历beanPostProcessorList,得到实例,执行beforeInitial方法**
5. InitializingBean的实现实例的话，调用相关的方法 initial
**6. 初始化后，遍历beanPostProcessorList,得到实例,执行afterInitial方法**


## 获取bean
1. 如果是单例：直接从singletonPool中获得
2. 如果是多例：现场创建并返回