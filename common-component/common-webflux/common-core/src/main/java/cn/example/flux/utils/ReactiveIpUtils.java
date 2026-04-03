package cn.example.flux.utils;

import org.springframework.http.server.reactive.ServerHttpRequest;

import cn.example.common.utils.IpParser;

public class ReactiveIpUtils {
    public static String getIpAddr(ServerHttpRequest request) {
        if (request == null) return "unknown";
        return IpParser.parse(
                request.getHeaders().getFirst("x-forwarded-for"),
                request.getHeaders().getFirst("Proxy-Client-IP"),
                request.getHeaders().getFirst("WL-Proxy-Client-IP"),
                request.getRemoteAddress() != null ?
                        request.getRemoteAddress().getAddress().getHostAddress() : null
        );
    }
}
