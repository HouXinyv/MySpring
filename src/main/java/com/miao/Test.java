package com.miao;

import com.miao.service.UserService;
import com.miao.service.UserServiceImpl;
import com.spring.MiaoApplicationContext;

public class Test {
    public static void main(String[] args) {
        AppConfig appConfig = new AppConfig(); //ctrl alt v提取变量
        MiaoApplicationContext applicationContext = new MiaoApplicationContext(appConfig.getClass());
        UserService userService = (UserService) applicationContext.getBean("userServiceImpl");
        userService.test();
//        System.out.println(applicationContext.getBean("userService"));
//        System.out.println(applicationContext.getBean("userService"));
//        System.out.println(applicationContext.getBean("userService"));
    }
}
