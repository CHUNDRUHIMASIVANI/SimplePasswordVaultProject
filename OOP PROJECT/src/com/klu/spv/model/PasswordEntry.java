package com.klu.spv.model;

import java.io.Serializable;
import java.time.LocalDateTime;

public class PasswordEntry implements Serializable {

    private String site;
    private String username;
    private String encryptedPassword;
    private LocalDateTime createdDate;

    // Constructor
    public PasswordEntry(String site, String username, String encryptedPassword) {
        this.site = site;
        this.username = username;
        this.encryptedPassword = encryptedPassword;
        this.createdDate = LocalDateTime.now();
    }

    // Getters
    public String getSite() {
        return site;
    }

    public String getUsername() {
        return username;
    }

    public String getEncryptedPassword() {
        return encryptedPassword;
    }

    public LocalDateTime getCreatedDate() {
        return createdDate;
    }
}