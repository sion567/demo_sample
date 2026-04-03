package cn.example.common.utils;

public class IpParser {
    private static final String UNKNOWN = "unknown";

    /**
     * 从各种 Header 和 原始地址中解析真实 IP
     */
    public static String parse(String xForwardedFor, String proxyClientIp,
                               String wlProxyClientIp, String remoteAddr) {

        String ip = xForwardedFor;
        if (isInvalid(ip)) ip = proxyClientIp;
        if (isInvalid(ip)) ip = wlProxyClientIp;

        if (isInvalid(ip)) {
            ip = remoteAddr;
        }

        if (ip == null) return UNKNOWN;

        // 处理多级代理和本地回环
        ip = getFirstIp(ip);
        return "0:0:0:0:0:0:0:1".equals(ip) ? "127.0.0.1" : ip;
    }

    private static boolean isInvalid(String ip) {
        return ip == null || ip.isEmpty() || UNKNOWN.equalsIgnoreCase(ip);
    }

    private static String getFirstIp(String ip) {
        if (ip != null && ip.contains(",")) {
            return ip.split(",")[0].trim();
        }
        return ip;
    }
}
