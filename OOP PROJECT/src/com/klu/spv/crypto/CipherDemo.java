package com.klu.spv.crypto;

public class CipherDemo {

    public static void main(String[] args) {

        // Using XorCipher to demonstrate the Cipher interface
        Cipher cipher = new XorCipher();

        String plain = "MySecret123!";
        String salt = "MySalt";

        System.out.println("=== Cipher Interface Demo (Using XorCipher) ===");

        // Encrypt the password
        String encrypted = cipher.encrypt(plain, salt);
        System.out.println("Encrypted Password: " + encrypted);

        // Decrypt the password
        String decrypted = cipher.decrypt(encrypted, salt);
        System.out.println("Decrypted Password: " + decrypted);

        System.out.println("\nDemo Completed Successfully.");
    }
}