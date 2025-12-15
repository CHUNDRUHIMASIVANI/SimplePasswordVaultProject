package com.klu.spv.io;

import java.io.FileWriter;
import java.io.PrintWriter;
import java.time.LocalDateTime;

public class AuditLogger {

    private static final String LOG_FILE = "audit_log.txt";

    // Write a log entry with timestamp
    public static void log(String action, String site) {
        try (PrintWriter out = new PrintWriter(new FileWriter(LOG_FILE, true))) {
            out.println(LocalDateTime.now() + " , " + action + " , " + site);
        } catch (Exception e) {
            System.out.println("Error writing log: " + e.getMessage());
        }
    }
}