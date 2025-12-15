package com.klu.spv.io;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigLoader {

    private static final String CONFIG_FILE = "policies.cfg";

    public static Properties loadConfig() {
        Properties props = new Properties();

        try (FileInputStream fis = new FileInputStream(CONFIG_FILE)) {
            props.load(fis);
        } catch (IOException e) {
            System.out.println("Config file not found. Using default policy.");
        }

        return props;
    }
}