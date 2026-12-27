package com.ashutosh.employee.util;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import java.nio.charset.StandardCharsets;

public final class PasswordUtil {

    private static final BCryptPasswordEncoder PASSWORD_ENCODER =
            new BCryptPasswordEncoder(12);

    private PasswordUtil() {
    }

    public static String hashPassword(String rawPassword) {

        if (rawPassword == null || rawPassword.isBlank()) {
            throw new IllegalArgumentException(
                    "Password cannot be empty."
            );
        }

        if (rawPassword.getBytes(StandardCharsets.UTF_8).length > 72) {
            throw new IllegalArgumentException(
                    "Password cannot exceed 72 bytes."
            );
        }

        return PASSWORD_ENCODER.encode(rawPassword);
    }

    public static boolean verifyPassword(
            String rawPassword, String hashedPassword) {

        if (rawPassword == null || rawPassword.isBlank()
                || hashedPassword == null || hashedPassword.isBlank()) {
            return false;
        }

        if (rawPassword.getBytes(StandardCharsets.UTF_8).length > 72) {
            return false;
        }

        return PASSWORD_ENCODER.matches(
                rawPassword, hashedPassword
        );
    }
}