package cn.example.security.utils;

import cn.example.common.utils.IpParser;
import jakarta.servlet.http.HttpServletRequest;

public class ServletIpUtils {
    public static String getIpAddr(HttpServletRequest request) {
        if (request == null) return "unknown";
        return IpParser.parse(
                request.getHeader("x-forwarded-for"),
                request.getHeader("Proxy-Client-IP"),
                request.getHeader("WL-Proxy-Client-IP"),
                request.getRemoteAddr()
        );
    }
}
