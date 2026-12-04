package com.jetbrains.learn.productservicemarbatch.configs;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class RestClientConfig {

    @Bean
    public RestClient getRestClient(){
        RestClient.Builder builder = RestClient.builder();
        return builder.build();
    }
}
