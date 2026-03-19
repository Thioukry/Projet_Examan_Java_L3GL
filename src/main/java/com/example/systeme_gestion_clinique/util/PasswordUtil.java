package com.example.systeme_gestion_clinique.util;


import org.mindrot.jbcrypt.BCrypt;

public class PasswordUtil {
    public static String hash(String plainText) {
        return BCrypt.hashpw(plainText, BCrypt.gensalt());
    }
    public static boolean check(String plainText, String hashed) {
        return BCrypt.checkpw(plainText, hashed);
    }
}