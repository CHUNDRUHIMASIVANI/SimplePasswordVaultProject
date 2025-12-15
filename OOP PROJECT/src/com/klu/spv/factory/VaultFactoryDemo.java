package com.klu.spv.factory;

import com.klu.spv.crypto.Cipher;
import com.klu.spv.crypto.XorCipher;
import com.klu.spv.model.PasswordEntry;
import com.klu.spv.vault.Vault;

public class VaultFactoryDemo {

    public static void main(String[] args) {

        System.out.println("=== VaultFactory Demo ===");

        // Step 1: Create cipher for encryption
        Cipher cipher = new XorCipher();
        String saltKey = "DemoSalt";

        // Step 2: Get vault using factory pattern
        Vault vault = VaultFactory.getVault("file", cipher, saltKey);

        System.out.println("Vault object created using VaultFactory: " + vault.getClass().getSimpleName());

        // Step 3: Create a password entry
        String plainPassword = "FactoryTest123!";
        String encrypted = cipher.encrypt(plainPassword, saltKey);

        PasswordEntry entry = new PasswordEntry(
                "Instagram",
                "demo_user",
                encrypted
        );

        // Step 4: Add entry to vault
        vault.addEntry(entry);
        System.out.println("✔ Entry added using factory-created vault.");

        // Step 5: Retrieve the entry
        PasswordEntry retrieved = vault.retrieve("Instagram");

        if (retrieved != null) {
            String decrypted = cipher.decrypt(retrieved.getEncryptedPassword(), saltKey);

            System.out.println("\nRetrieved Entry:");
            System.out.println("Site: " + retrieved.getSite());
            System.out.println("Username: " + retrieved.getUsername());
            System.out.println("Decrypted Password: " + decrypted);
        }

        System.out.println("\n=== Demo Completed Successfully ===");
    }
}