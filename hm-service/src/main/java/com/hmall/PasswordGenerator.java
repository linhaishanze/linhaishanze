package com.hmall;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class PasswordGenerator {
    public static void main(String[] args) {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

        // 尝试一些常见密码
        String[] commonPasswords = {
                "123456", "12345678", "password", "jack", "jack123",
                "hmall", "123", "123123", "111111", "000000"
        };

        System.out.println("=== 尝试常见密码的BCrypt哈希 ===");
        for (String pwd : commonPasswords) {
            String encoded = encoder.encode(pwd);
            System.out.println("密码: " + pwd + " -> " + encoded);
        }

        // 生成您想要设置的新密码
        System.out.println("\n=== 新密码生成 ===");
        String newPassword = "123456";  // 修改为您想要的密码
        String newEncoded = encoder.encode(newPassword);
        System.out.println("新密码: " + newPassword);
        System.out.println("加密后: " + newEncoded);
        System.out.println("\nSQL更新语句:");
        System.out.println("UPDATE user SET password = '" + newEncoded + "' WHERE id = 1;");
    }
}