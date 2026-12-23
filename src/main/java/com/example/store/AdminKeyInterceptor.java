package com.example.store;

import jakarta.servlet.http.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class AdminKeyInterceptor implements HandlerInterceptor {
    private final String adminKey;

    public AdminKeyInterceptor(@Value("${admin.key}") String adminKey) {
        this.adminKey = adminKey;
    }

    @Override
    public boolean preHandle(HttpServletRequest req, HttpServletResponse res, Object handler) throws Exception {
        String path = req.getRequestURI();
        String method = req.getMethod();

        boolean isPublic =
                (path.equals("/api/products") && method.equals("GET")) ||
                        (path.startsWith("/api/products/") && method.equals("GET")) ||
                        (path.equals("/api/orders") && method.equals("POST")) ||
                        (path.matches("/api/orders/\\d+/verify") && method.equals("POST"));

        if (isPublic) return true;

        String key = req.getHeader("X-Admin-Key");
        if (adminKey != null && !adminKey.isBlank() && adminKey.equals(key)) return true;

        res.setStatus(401);
        res.setContentType("application/json");
        res.getWriter().write("{\"error\":\"Admin key required\"}");
        return false;
    }
}