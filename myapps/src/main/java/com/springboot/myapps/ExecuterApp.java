package com.springboot.myapps;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class ExecuterApp {

    private final ISocialMediaApps  socialMediaApps;

    public ExecuterApp(ISocialMediaApps socialMediaApps) {
        this.socialMediaApps = socialMediaApps;
    }

    public void getUserFeedsFromSocialMediaApps() {
        socialMediaApps.getFeeds();
    }
}
