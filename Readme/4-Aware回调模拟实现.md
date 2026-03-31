# 背景
如果我们想要实现每个bean内有一个属性beanName能够自动初始化为bean的名字。  
直接用@Autowired肯定是不行的，因为你beanName是String类型，不是现成的bean.  
Spring提供了一个BeanNameAware类来实现这个需求。我们本节课就是要复现一下这个。  

# 自己的思考
再定义一个新的注解，然后创建bean的时候解析这个注解，解析到就把bean的名称赋值给他

# Spring的实现
Spring提供了一个接口BeanNameAware, 我们自己的类实现BeanNameAware，即可重写他的方法：setBeanName(String name)  

# 再次思考
之前的思考虽然也能，但是很死板，用户不能做一些自定义的操作。把重写的接口给用户后，用户就可以实现比如转为小写，总之拥有了更高的自由度

创建Bean的时候，判断是不是BeanNameAware的实现类，如果是的话，调用setBeanName(name)方法

# 本节步骤
0. 创建BeanNameAware接口
1. creatBean的时候把beanName也传递进来
2. creatBean的过程中，判断是不是BeanNameAware的实现类，如果是的话，调用setBeanName(name)方法