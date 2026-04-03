package cn.example.common.utils;

import org.apache.commons.lang3.StringUtils;

/**
 * 通用脱敏工具类
 * 适用于：审计日志、风险预警、流程审批记录脱敏
 */
public class DesensitizeUtils {

    // ==================== 常用脱敏规则 ====================

    /**
     * 姓名：只保留第一个字
     */
    public static String name(String fullName) {
        if (StringUtils.isBlank(fullName)) {
            return "";
        }
        return fullName.charAt(0) + StringUtils.repeat("*", fullName.length() - 1);
    }

    /**
     * 手机号：138****1234
     */
    public static String phone(String phone) {
        if (StringUtils.isBlank(phone) || phone.length() < 11) {
            return phone;
        }
        return phone.substring(0, 3) + "****" + phone.substring(7);
    }

    /**
     * 身份证号：前6位 + **** + 后4位
     */
    public static String idCard(String idCard) {
        if (StringUtils.isBlank(idCard) || idCard.length() < 18) {
            return idCard;
        }
        return idCard.substring(0, 6) + "**********" + idCard.substring(16);
    }

    /**
     * 银行卡：前6位 + **** + 后4位
     */
    public static String bankCard(String cardNo) {
        if (StringUtils.isBlank(cardNo) || cardNo.length() < 10) {
            return cardNo;
        }
        return cardNo.substring(0, 6) + "******" + cardNo.substring(cardNo.length() - 4);
    }

    /**
     * 邮箱：前面1位 + ****@域名
     */
    public static String email(String email) {
        if (StringUtils.isBlank(email) || !email.contains("@")) {
            return email;
        }
        int index = email.indexOf("@");
        String pre = email.substring(0, 1);
        String suffix = email.substring(index);
        return pre + "****" + suffix;
    }

    /**
     * 地址：只保留省市区，详细地址打码
     */
    public static String address(String address) {
        if (StringUtils.isBlank(address)) {
            return "";
        }
        if (address.length() < 8) {
            return address;
        }
        return address.substring(0, 8) + "********";
    }

    // ==================== 通用中间打码 ====================

    /**
     * 通用中间脱敏：保留前 left 位，后 right 位，中间打 *
     */
    public static String middle(String str, int left, int right) {
        if (StringUtils.isBlank(str)) {
            return "";
        }
        int len = str.length();
        if (left >= len) {
            return str;
        }
        if (left + right >= len) {
            return str;
        }
        String prefix = str.substring(0, left);
        String suffix = str.substring(len - right);
        return prefix + StringUtils.repeat("*", len - left - right) + suffix;
    }

    /**
     * 右侧脱敏：保留前 n 位，后面全部 *
     */
    public static String right(String str, int retain) {
        if (StringUtils.isBlank(str)) {
            return "";
        }
        if (retain >= str.length()) {
            return str;
        }
        return str.substring(0, retain) + StringUtils.repeat("*", str.length() - retain);
    }
}
