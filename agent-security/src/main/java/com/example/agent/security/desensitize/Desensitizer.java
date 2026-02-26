package com.example.agent.security.desensitize;

/**
 * 数据脱敏工具
 */
public class Desensitizer {

    /**
     * 手机号脱敏：138****1234
     */
    public static String phone(String phone) {
        if (phone == null || phone.length() < 7) {
            return phone;
        }
        return phone.substring(0, 3) + "****" + phone.substring(phone.length() - 4);
    }

    /**
     * 身份证号脱敏：110***********1234
     */
    public static String idCard(String idCard) {
        if (idCard == null || idCard.length() < 8) {
            return idCard;
        }
        return idCard.substring(0, 3) + "***********" + idCard.substring(idCard.length() - 4);
    }

    /**
     * 姓名脱敏：张*
     */
    public static String name(String name) {
        if (name == null || name.isEmpty()) {
            return name;
        }
        return name.charAt(0) + "*".repeat(name.length() - 1);
    }

    /**
     * 银行卡号脱敏：6222****1234
     */
    public static String bankCard(String cardNo) {
        if (cardNo == null || cardNo.length() < 8) {
            return cardNo;
        }
        return cardNo.substring(0, 4) + "****" + cardNo.substring(cardNo.length() - 4);
    }

    /**
     * 邮箱脱敏：a***@example.com
     */
    public static String email(String email) {
        if (email == null || !email.contains("@")) {
            return email;
        }
        int atIndex = email.indexOf("@");
        if (atIndex <= 1) {
            return email;
        }
        return email.charAt(0) + "***" + email.substring(atIndex);
    }

    /**
     * 地址脱敏：保留省市，其余用*
     */
    public static String address(String address) {
        if (address == null || address.length() < 6) {
            return address;
        }
        // 简单实现：保留前6个字符
        return address.substring(0, 6) + "****";
    }

    /**
     * 通用脱敏：保留前后各n位
     */
    public static String mask(String str, int keepPrefix, int keepSuffix) {
        if (str == null || str.length() <= keepPrefix + keepSuffix) {
            return str;
        }
        int maskLen = str.length() - keepPrefix - keepSuffix;
        return str.substring(0, keepPrefix) + "*".repeat(maskLen) + str.substring(str.length() - keepSuffix);
    }
}
