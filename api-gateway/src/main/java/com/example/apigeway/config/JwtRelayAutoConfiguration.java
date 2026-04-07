package com.example.apigeway.config;

import com.example.apigeway.filter.JwtRelayFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.function.HandlerFilterFunction;
import org.springframework.web.servlet.function.RouterFunction;
import org.springframework.web.servlet.function.RouterFunctions;
import org.springframework.web.servlet.function.ServerResponse;

@Configuration
public class JwtRelayAutoConfiguration {

    @Bean
    public HandlerFilterFunction<ServerResponse, ServerResponse> jwtRelayFilter() {
        return new JwtRelayFilter();
    }
}

