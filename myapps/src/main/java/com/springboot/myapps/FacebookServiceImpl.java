package com.springboot.myapps;

import org.springframework.stereotype.Component;

@Component
public class FacebookServiceImpl implements  ISocialMediaApps {

    public FacebookServiceImpl() {
        System.out.println("*** FaceBookServiceImpl object is created ***");
    }

    @Override
    public void getFeeds() {
        System.out.println("*** Get feeds from Facebook ***");
    }
}
