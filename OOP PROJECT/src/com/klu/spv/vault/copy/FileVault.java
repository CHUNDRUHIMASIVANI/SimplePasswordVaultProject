package com.klu.spv.vault.copy;

import com.klu.spv.model.PasswordEntry;
import com.klu.spv.crypto.Cipher;

import java.io.*;
import java.time.LocalDateTime;
import java.util.Map;

public class FileVault extends Vault {

    private final String VAULT_FILE = "vault.dat";
    private final String LOG_FILE = "audit_log.txt";

    public FileVault(Cipher cipher, String saltKey) {
        super(cipher, saltKey);
    }

    @Override
    public void save() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(VAULT_FILE))) {

            oos.writeObject(entries);
            log("Saved vault with " + entries.size() + " entries.");

        } catch (Exception e) {
            log("Error saving vault: " + e.getMessage());
        }
    }

    @Override
    public void load() {
        File file = new File(VAULT_FILE);

        if (!file.exists()) {
            log("vault.dat not found. Creating new vault.");
            return;
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {

            entries = (Map<String, PasswordEntry>) ois.readObject();
            log("Vault loaded successfully. Total entries: " + entries.size());

        } catch (Exception e) {
            log("Error loading vault: " + e.getMessage());
        }
    }

    // Log actions into audit_log.txt
    private void log(String message) {
        try (FileWriter fw = new FileWriter(LOG_FILE, true);
             BufferedWriter bw = new BufferedWriter(fw);
             PrintWriter out = new PrintWriter(bw)) {

            out.println(LocalDateTime.now() + " - " + message);

        } catch (IOException ignored) {}
    }
}