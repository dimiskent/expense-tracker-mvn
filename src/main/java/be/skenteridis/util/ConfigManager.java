package be.skenteridis.util;

import java.io.*;
import java.util.Properties;

public class ConfigManager {
    private static final Properties props = new Properties();

    static {
        try(InputStream stream = ConfigManager.class.getClassLoader().getResourceAsStream("config.properties")) {
            if(stream == null) throw new RuntimeException("Configuration file cannot be found!");
            props.load(stream);
        } catch (Exception e) {
            throw new RuntimeException("Couldn't load configuration: " + e.getMessage());
        }
    }

    public static String get(String key) {
        return props.getProperty(key);
    }
}
