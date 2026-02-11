package com.discovery.gateway.filter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.MDC;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.UUID;

@Component
public class TransactionIdFilter extends OncePerRequestFilter {

    public static final String HEADER = "X-Transaction-Id";

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {

        String txId = request.getHeader(HEADER);
        if (txId == null || txId.isBlank()) {
            txId = UUID.randomUUID().toString();
        }

        // put into logs
        MDC.put("txId", txId);

        // add to response so you can see it in curl
        response.setHeader(HEADER, txId);

        // also forward it to downstream services
        request.setAttribute(HEADER, txId);

        try {
            filterChain.doFilter(request, response);
        } finally {
            MDC.remove("txId");
        }
    }
}

