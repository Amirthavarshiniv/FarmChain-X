package com.farmchainx.farmchainx.util;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class PasswordHashGenerator {
    public static void main(String[] args) {
        String rawPassword = "admin123"; // you can change this
        String encodedPassword = new BCryptPasswordEncoder().encode(rawPassword);
        System.out.println("BCrypt hash for '" + rawPassword + "':");
        System.out.println(encodedPassword);
    }
}
