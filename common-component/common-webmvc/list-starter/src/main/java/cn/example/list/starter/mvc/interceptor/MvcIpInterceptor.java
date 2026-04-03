package cn.example.list.starter.mvc.interceptor;

import org.springframework.web.servlet.HandlerInterceptor;

import cn.example.logic.service.list.service.BlackWhiteListService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class MvcIpInterceptor implements HandlerInterceptor {
    private final BlackWhiteListService service;

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        String clientIp = ServletIpUtils.getIpAddr(request);
        if (!service.isIpAllowed(clientIp)) {
            response.setStatus(403);
            return false;
        }
        return true;
    }
}
