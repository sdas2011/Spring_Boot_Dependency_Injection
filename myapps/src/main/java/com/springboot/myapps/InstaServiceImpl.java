package com.springboot.myapps;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
public class InstaServiceImpl  implements  ISocialMediaApps {
    public InstaServiceImpl() {
        System.out.println("**** InstaService object created ****");
    }
    @Override
    public void getFeeds() {
        System.out.println("**** Get feeds from Insta ****");
    }
}
