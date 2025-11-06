package com.coursemanagement.utils;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Base64;

/**
 * Password Utility Class
 * 
 * Provides secure password hashing and verification using SHA-256 with salt.
 * This ensures passwords are never stored in plaintext.
 * 
 * Security Reference: https://www.baeldung.com/sha-256-hashing-java
 * 
 * @author Course Management System Team
 * @version 1.0
 */
public class PasswordUtil {
    
    private static final String ALGORITHM = "SHA-256";
    private static final int SALT_LENGTH = 16;
    
    /**
     * Generates a random salt for password hashing
     * 
     * @return Base64-encoded salt string
     */
    public static String generateSalt() {
        SecureRandom random = new SecureRandom();
        byte[] salt = new byte[SALT_LENGTH];
        random.nextBytes(salt);
        return Base64.getEncoder().encodeToString(salt);
    }
    
    /**
     * Hashes a password with the given salt
     * 
     * @param password The plaintext password
     * @param salt The salt to use for hashing
     * @return Base64-encoded hashed password
     */
    public static String hashPassword(String password, String salt) {
        try {
            MessageDigest md = MessageDigest.getInstance(ALGORITHM);
            md.update(Base64.getDecoder().decode(salt));
            byte[] hashedPassword = md.digest(password.getBytes());
            return Base64.getEncoder().encodeToString(hashedPassword);
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("Error hashing password", e);
        }
    }
    
    /**
     * Hashes a password with a new random salt
     * Returns both the hash and salt separated by a colon
     * 
     * @param password The plaintext password
     * @return String in format "hash:salt"
     */
    public static String hashPasswordWithSalt(String password) {
        String salt = generateSalt();
        String hash = hashPassword(password, salt);
        return hash + ":" + salt;
    }
    
    /**
     * Verifies a password against a stored hash
     * 
     * @param password The plaintext password to verify
     * @param storedHash The stored hash in format "hash:salt"
     * @return true if password matches, false otherwise
     */
    public static boolean verifyPassword(String password, String storedHash) {
        try {
            String[] parts = storedHash.split(":");
            if (parts.length != 2) {
                return false;
            }
            String hash = parts[0];
            String salt = parts[1];
            String computedHash = hashPassword(password, salt);
            return hash.equals(computedHash);
        } catch (Exception e) {
            return false;
        }
    }
    
    /**
     * Simple password for demo/testing purposes
     * For production, remove this and use proper hashing only
     * 
     * @param password The plaintext password
     * @return The hashed password with salt
     */
    public static String simpleHash(String password) {
        return hashPasswordWithSalt(password);
    }
}
