package com.ashutosh.employee;

import com.ashutosh.employee.util.PasswordUtil;

public class PasswordUtilTest {

    public static void main(String[] args) {

        String password = "Hello@123";

        String hash1 = PasswordUtil.hashPassword(password);
        String hash2 = PasswordUtil.hashPassword(password);

        System.out.println("First hash: " + hash1);
        System.out.println("Second hash: " + hash2);

        System.out.println("Hashes are different: "
                + !hash1.equals(hash2));

        System.out.println("Correct password: "
                + PasswordUtil.verifyPassword("Hello@123", hash1));

        System.out.println("Incorrect password: "
                + PasswordUtil.verifyPassword("Wrong@123", hash1));

        System.out.println("Empty password: "
                + PasswordUtil.verifyPassword("", hash1));

        System.out.println("Null password: "
                + PasswordUtil.verifyPassword(null, hash1));

        System.out.println("Hash length: " + hash1.length());
    }
}