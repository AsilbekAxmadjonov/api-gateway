package com.discovery.gateway.config;

import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class GatewayRestClientConfig {

    @Bean
    @LoadBalanced
    RestClient restClient(RestClient.Builder builder) {
        return builder.build();
    }
}
