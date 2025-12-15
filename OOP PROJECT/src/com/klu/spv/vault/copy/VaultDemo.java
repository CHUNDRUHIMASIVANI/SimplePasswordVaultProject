package com.klu.spv.vault.copy;

import com.klu.spv.crypto.Cipher;
import com.klu.spv.crypto.XorCipher;
import com.klu.spv.model.PasswordEntry;

public class VaultDemo {

    public static void main(String[] args) {

        System.out.println("=== Vault Demo (Using FileVault) ===");

        // Create XOR Cipher (Strategy Pattern)
        Cipher cipher = new XorCipher();
        String saltKey = "MySaltKey";

        // Vault is abstract → use FileVault implementation
        FileVault vault = new FileVault(cipher, saltKey);

        // Load existing vault.dat
        vault.load();

        // Create a new entry
        String plainPwd = "MyPassword123!";
        String encrypted = cipher.encrypt(plainPwd, saltKey);

        PasswordEntry entry = new PasswordEntry(
                "Facebook",
                "demo_user",
                encrypted
        );

        // Add entry to vault
        vault.addEntry(entry);
        System.out.println("✔ Entry added to vault.");

        // Retrieve entry
        PasswordEntry retrieved = vault.retrieve("Facebook");

        if (retrieved != null) {
            String decrypted = cipher.decrypt(retrieved.getEncryptedPassword(), saltKey);

            System.out.println("\nRetrieved Entry:");
            System.out.println("Site: " + retrieved.getSite());
            System.out.println("Username: " + retrieved.getUsername());
            System.out.println("Decrypted Password: " + decrypted);
        }

        // Delete the entry
        vault.delete("Facebook");
        System.out.println("\n✔ Entry deleted from vault.");

        System.out.println("\n=== Demo Finished ===");
    }
}