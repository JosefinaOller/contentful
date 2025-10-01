package com.mobydigital.academy.contentful.config;

import com.contentful.java.cda.CDAClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ContentfulConfig {

    @Value("${contentful.spaceId}")
    private String spaceId;
    @Value("${contentful.accessToken}")
    private String accessToken;

    @Bean
    public CDAClient contentfulClient(){
        return CDAClient.builder()
                .setSpace(spaceId)
                .setToken(accessToken)
                .build();
    }
}
