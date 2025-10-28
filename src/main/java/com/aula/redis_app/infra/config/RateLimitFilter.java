package com.aula.redis_app.infra.config;

import com.aula.redis_app.services.RateLimiterService;
import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.logging.LogRecord;

@Component
public class RateLimitFilter implements Filter {

    private final RateLimiterService service;

    public RateLimitFilter(RateLimiterService service) {
        this.service = service;
    }

    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
        HttpServletRequest req = (HttpServletRequest) servletRequest;
        HttpServletResponse res = (HttpServletResponse) servletResponse;

        String clienteIp = req.getRemoteAddr();

        boolean allowed = service.isAllowed(clienteIp);

        if(!allowed){
            res.setStatus(429);
            res.getWriter().write("Rate limit exceeded. Try again later");
            return;
        }

        filterChain.doFilter(servletRequest, servletResponse);


    }
}
