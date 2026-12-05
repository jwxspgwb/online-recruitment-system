package com.recruit.util;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/**
 * 密码工具类：注册时对密码做 MD5 摘要后再存入数据库，
 * 避免明文保存密码，提高数据安全性。
 */
public class PasswordUtil {

    public static String md5(String text) {
        try {
            MessageDigest md = MessageDigest.getInstance("MD5");
            byte[] bytes = md.digest(text.getBytes("UTF-8"));
            StringBuilder sb = new StringBuilder();
            for (byte b : bytes) {
                String hex = Integer.toHexString(b & 0xff);
                if (hex.length() == 1) {
                    sb.append('0');
                }
                sb.append(hex);
            }
            return sb.toString();
        } catch (Exception e) {
            e.printStackTrace();
            return text;
        }
    }

    public static void main(String[] args) throws NoSuchAlgorithmException {
        System.out.println(md5("123456"));
    }
}
