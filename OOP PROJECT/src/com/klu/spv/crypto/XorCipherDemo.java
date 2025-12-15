package com.klu.spv.crypto;

public class XorCipherDemo {

    public static void main(String[] args) {

        // Create a XorCipher instance
        Cipher cipher = new XorCipher();

        // Sample password and salt
        String plainText = "MyPassword123!";
        String salt = "MySaltKey";

        System.out.println("=== XOR Cipher Demo ===");

        // Encrypt the plain text
        String encrypted = cipher.encrypt(plainText, salt);
        System.out.println("Encrypted Text: " + encrypted);

        // Decrypt the encrypted text
        String decrypted = cipher.decrypt(encrypted, salt);
        System.out.println("Decrypted Text: " + decrypted);

        System.out.println("=== Demo Completed Successfully ===");
    }
}