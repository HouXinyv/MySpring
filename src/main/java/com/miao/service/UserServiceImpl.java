package com.miao.service;

import com.spring.*;

@Component("userServiceImpl")
@Scope("prototype")
public class UserServiceImpl implements UserService, BeanNameAware, InitializingBean {
    @Autowired
    private OrderService orderService;

    private String beanName;

    public void test(){
        System.out.println(orderService);
        System.out.println(beanName);
    }

    @Override
    public void setBeanName(String name){ //子类重写父类方法的时候，访问权限只能扩大
        beanName = name;
    }

    @Override
    public void afterPropertiesSet() throws Exception {
        System.out.println("执行初始化");
    }
}
