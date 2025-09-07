package com.example.interceptor_api;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.beans.factory.annotation.Autowired;

@Component
@Slf4j
public class CustomInterceptor implements HandlerInterceptor {

    private static final String HEADER_IDENTITY = "X-Athenticated-Identity";
    private static final String ERROR_MISSING_HEADER = "Missing X-Athenticated-Identity header";
    private static final String ERROR_INVALID_HEADER = "Invalid identity header";

    private final IdentityDecoder identityDecoder;


    @Autowired
    public CustomInterceptor(IdentityDecoder identityDecoder) {
        this.identityDecoder = identityDecoder;
    }

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        String header = request.getHeader(HEADER_IDENTITY);
        log.info("Intercepting request to URI: {}", request.getRequestURI());
        if (header == null) {
            response.sendError(HttpServletResponse.SC_FORBIDDEN, ERROR_MISSING_HEADER);
            return false;
        }
        try {
            String decoded = identityDecoder.decode(header);
            log.info("Decoded identity: {}", decoded);
        } catch (Exception e) {
            response.sendError(HttpServletResponse.SC_FORBIDDEN, ERROR_INVALID_HEADER);
            return false;
        }
        return true;
    }
}
