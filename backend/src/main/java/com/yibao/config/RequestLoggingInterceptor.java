package com.yibao.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@Component
public class RequestLoggingInterceptor implements HandlerInterceptor {

    private static final Logger logger = LoggerFactory.getLogger(RequestLoggingInterceptor.class);
    private static final String START_TIME_ATTR = "startTime";

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        long startTime = System.currentTimeMillis();
        request.setAttribute(START_TIME_ATTR, startTime);

        if (logger.isDebugEnabled()) {
            logger.debug(">>> 请求开始: {} {} from {}", 
                request.getMethod(),
                request.getRequestURI(),
                getClientIP(request)
            );
        }

        return true;
    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, 
                                Object handler, Exception ex) {
        Long startTime = (Long) request.getAttribute(START_TIME_ATTR);
        long duration = System.currentTimeMillis() - (startTime != null ? startTime : 0);

        int status = response.getStatus();
        String logLevel = status >= 400 ? "WARN" : "INFO";

        if ("WARN".equals(logLevel)) {
            logger.warn("<<< 响应完成: {} {} - 状态码: {}, 耗时: {}ms", 
                request.getMethod(),
                request.getRequestURI(),
                status,
                duration
            );
        } else {
            logger.info("<<< 响应完成: {} {} - 状态码: {}, 耗时: {}ms", 
                request.getMethod(),
                request.getRequestURI(),
                status,
                duration
            );
        }

        // 慢请求警告（超过1秒）
        if (duration > 1000) {
            logger.warn("慢请求警告: {} {} 耗时: {}ms", 
                request.getMethod(),
                request.getRequestURI(),
                duration
            );
        }
    }

    private String getClientIP(HttpServletRequest request) {
        String xForwardedFor = request.getHeader("X-Forwarded-For");
        if (xForwardedFor != null && !xForwardedFor.isEmpty() && !"unknown".equalsIgnoreCase(xForwardedFor)) {
            return xForwardedFor.split(",")[0].trim();
        }

        String xRealIP = request.getHeader("X-Real-IP");
        if (xRealIP != null && !xRealIP.isEmpty() && !"unknown".equalsIgnoreCase(xRealIP)) {
            return xRealIP;
        }

        return request.getRemoteAddr();
    }
}
