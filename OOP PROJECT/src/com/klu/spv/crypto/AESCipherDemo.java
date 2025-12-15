package com.klu.spv.crypto;

public class AESCipherDemo {

    public static void main(String[] args) {

        Cipher cipher = new AESCipher();  // Using the stub implementation

        String plain = "MyPassword123";
        String salt = "SaltKey";

        System.out.println("=== AES Cipher Demo ===");

        try {
            String encrypted = cipher.encrypt(plain, salt);
            System.out.println("Encrypted Password: " + encrypted);

        } catch (UnsupportedOperationException e) {
            System.out.println("AES encryption not available: " + e.getMessage());
        }

        try {
            String decrypted = cipher.decrypt("SomeCipherText", salt);
            System.out.println("Decrypted Password: " + decrypted);

        } catch (UnsupportedOperationException e) {
            System.out.println("AES decryption not available: " + e.getMessage());
        }

        System.out.println("Demo finished.");
    }
}