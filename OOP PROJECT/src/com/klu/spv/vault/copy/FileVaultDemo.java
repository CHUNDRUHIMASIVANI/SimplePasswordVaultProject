package com.klu.spv.vault.copy;

import com.klu.spv.crypto.Cipher;
import com.klu.spv.crypto.XorCipher;
import com.klu.spv.model.PasswordEntry;

public class FileVaultDemo {

    public static void main(String[] args) {

        System.out.println("=== FileVault Demo ===");

        // Step 1: Create Cipher
        Cipher cipher = new XorCipher();
        String saltKey = "MySaltKey";

        // Step 2: Create FileVault using XOR encryption
        FileVault vault = new FileVault(cipher, saltKey);

        // Step 3: Load existing vault.dat
        vault.load();

        // Step 4: Create a sample entry
        PasswordEntry entry = new PasswordEntry(
                "Gmail",
                "demo@gmail.com",
                cipher.encrypt("MyPassword123!", saltKey)
        );

        // Step 5: Add entry to vault
        vault.addEntry(entry);
        System.out.println("Entry added to vault.");

        // Step 6: Save vault
        vault.save();
        System.out.println("Vault saved to vault.dat");

        // Step 7: Retrieve password
        PasswordEntry retrieved = vault.retrieve("Gmail");
        if (retrieved != null) {
            String decrypted = cipher.decrypt(retrieved.getEncryptedPassword(), saltKey);
            System.out.println("\nRetrieved Entry:");
            System.out.println("Site: " + retrieved.getSite());
            System.out.println("Username: " + retrieved.getUsername());
            System.out.println("Password (Decrypted): " + decrypted);
        }

        System.out.println("\nCheck vault.dat and audit_log.txt for saved data.");
        System.out.println("=== Demo Finished ===");
    }
}