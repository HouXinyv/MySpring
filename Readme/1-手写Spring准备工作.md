1. 无需增加任何依赖
2. 创建两个包：  
miao用来存使用spring的类  
spring包用来手写spring  
3. 先来想象一下我们手动开发一个spring项目
```java
// 以前的老写法，手动创建“经理”，spring boot会隐藏这个细节
ApplicationContext context = new ClassPathXmlApplicationContext("beans.xml");
User user = context.getBean(User.class);
```
4. 本节步骤
我们需要一个ApplicationContext和一个配置文件  
所以我们在spring包下创建：  
MiaoApplicationContext,他有一个参数是配置，所以我们再创建一个配置类AppConfig  
配置类需要注解@ComponentScan("com.miao.service")所以我们再创建一个注解和service包  
@ComponentScan他需要一个路径作为参数，所以里边写一个参数value  
service包下我们创建一个UserService，我们需要使用@Component注解  
所以我们创建一个@Component注解  

