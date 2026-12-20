package com.application.filter;

import com.application.util.MDCUtil;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.UUID;

@Component
@Order(1)
public class CorrelationIdFilter  extends OncePerRequestFilter {
    private static final Logger log =
            LoggerFactory.getLogger(CorrelationIdFilter.class);
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        String correlationId = UUID.randomUUID().toString();

        try {
            MDCUtil.setCorrelationId(correlationId);

            response.setHeader("X-Correlation-ID", correlationId);

            log.info("Incoming request: {} {}",
                    request.getMethod(),
                    request.getRequestURI());

            filterChain.doFilter(request, response);

        } finally {
            MDCUtil.clear();
        }

    }
}
