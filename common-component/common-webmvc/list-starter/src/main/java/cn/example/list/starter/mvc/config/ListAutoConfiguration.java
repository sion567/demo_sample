package cn.example.list.starter.mvc.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.condition.ConditionalOnWebApplication;
import org.springframework.boot.autoconfigure.condition.ConditionalOnWebApplication.Type;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import cn.example.core.list.provider.BlackWhiteListProvider;
import cn.example.list.starter.mvc.interceptor.MvcIpInterceptor;
import cn.example.logic.service.list.service.BlackWhiteListService;

@Configuration
@ConditionalOnWebApplication(type = Type.SERVLET)
public class ListAutoConfiguration implements WebMvcConfigurer {

    @Autowired
    private BlackWhiteListService service;

    /**
     * 注册 IP 黑白名单拦截器
     */
    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(new MvcIpInterceptor(service))
                .addPathPatterns("/**"); // 拦截所有路径
    }
}