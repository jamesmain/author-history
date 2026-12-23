package com.jamesmain.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class HttpClientConfig {

    private final HackerRankConfig hackerRankConfig;

    public HttpClientConfig(HackerRankConfig hackerRankConfig) {
        this.hackerRankConfig = hackerRankConfig;
    }

    @Bean
    public RestClient restClient(RestClient.Builder builder) {
        return builder
                .baseUrl(hackerRankConfig.getBaseUrl())
                .build();
    }
}
