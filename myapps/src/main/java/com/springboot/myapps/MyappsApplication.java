package com.springboot.myapps;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class MyappsApplication {
    public static void main(String[] args) {
        ConfigurableApplicationContext context = SpringApplication.run(MyappsApplication.class, args);
        System.out.println("#### spring boot run method executed ..... ####");
        ExecuterApp bean = context.getBean(ExecuterApp.class);
        bean.getUserFeedsFromSocialMediaApps();
	}

}
