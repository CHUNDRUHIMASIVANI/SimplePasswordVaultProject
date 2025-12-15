package com.klu.spv.vault.copy;

import com.klu.spv.model.PasswordEntry;
import com.klu.spv.crypto.Cipher;
import java.util.HashMap;
import java.util.Map;

public abstract class Vault {

    protected Map<String, PasswordEntry> entries = new HashMap<>();
    protected Cipher cipher;
    protected String saltKey;

    public Vault(Cipher cipher, String saltKey) {
        this.cipher = cipher;
        this.saltKey = saltKey;
    }

    // Add Entry
    public void addEntry(PasswordEntry p) {
        entries.put(p.getSite().toLowerCase(), p);
        save();
    }

    // Retrieve Entry
    public PasswordEntry retrieve(String site) {
        return entries.get(site.toLowerCase());
    }

    // Delete Entry
    public void delete(String site) {
        entries.remove(site.toLowerCase());
        save();
    }

    // ABSTRACT METHODS – must be implemented in FileVault
    public abstract void save();
    public abstract void load();
}