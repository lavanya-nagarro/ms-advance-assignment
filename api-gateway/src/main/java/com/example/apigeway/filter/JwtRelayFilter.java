package com.example.apigeway.filter;

import org.springframework.web.servlet.function.HandlerFilterFunction;
import org.springframework.web.servlet.function.HandlerFunction;
import org.springframework.web.servlet.function.ServerRequest;
import org.springframework.web.servlet.function.ServerResponse;


public class JwtRelayFilter implements HandlerFilterFunction<ServerResponse, ServerResponse> {

    @Override
    public ServerResponse filter(ServerRequest request, HandlerFunction<ServerResponse> next) throws Exception {

        String authHeader = request.headers().firstHeader("Authorization");

        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            request = ServerRequest.from(request)
                    .header("Authorization", authHeader)
                    .build();
        }

        return next.handle(request);
    }
}
