package com.klu.spv.factory;

import com.klu.spv.vault.Vault;
import com.klu.spv.vault.FileVault;
import com.klu.spv.crypto.Cipher;

public class VaultFactory {

    // Factory Pattern: choose vault type
    public static Vault getVault(String type, Cipher cipher, String saltKey) {

        if (type == null) {
            throw new IllegalArgumentException("Vault type cannot be null");
        }

        switch (type.toLowerCase()) {

            case "file":
                return new FileVault(cipher, saltKey);

            // you can add more vault types later
            // case "database":
            //     return new DatabaseVault(cipher, saltKey);

            default:
                throw new IllegalArgumentException("Unknown vault type: " + type);
        }
    }
}