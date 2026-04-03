package cn.example.list.starter.mvc.security.manager;

import java.util.function.Supplier;

import org.jspecify.annotations.Nullable;
import org.springframework.security.authorization.AuthorizationDecision;
import org.springframework.security.authorization.AuthorizationManager;
import org.springframework.security.authorization.AuthorizationResult;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.access.intercept.RequestAuthorizationContext;

import cn.example.common.security.strategy.AccessStrategy;
import cn.example.core.utils.ServletIpUtils;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class WebIpAuthorizationManager implements AuthorizationManager<RequestAuthorizationContext> {
    private final AccessStrategy strategy;

    @Override
    public @Nullable AuthorizationResult authorize(Supplier<? extends @Nullable Authentication> authentication, RequestAuthorizationContext context) {
        String ip = ServletIpUtils.getIpAddr(context.getRequest());
        String path = context.getRequest().getRequestURI();
        Long userId = getUserId(authentication.get());

        return new AuthorizationDecision(strategy.isAllowed(ip, userId, path));
    }

}
