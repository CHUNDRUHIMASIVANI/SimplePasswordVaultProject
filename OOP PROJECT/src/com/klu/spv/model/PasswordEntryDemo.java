package com.klu.spv.model;

public class PasswordEntryDemo {

    public static void main(String[] args) {

        // Create a sample encrypted password (just a demo string)
        String encryptedSample = "XyZ123Encrypted";

        // Create PasswordEntry object
        PasswordEntry entry = new PasswordEntry(
                "Gmail",
                "user@gmail.com",
                encryptedSample
        );

        // Print stored data
        System.out.println("=== Password Entry Demo ===");
        System.out.println("Site: " + entry.getSite());
        System.out.println("Username: " + entry.getUsername());
        System.out.println("Encrypted Password: " + entry.getEncryptedPassword());
        System.out.println("Created on: " + entry.getCreatedDate());
    }
}