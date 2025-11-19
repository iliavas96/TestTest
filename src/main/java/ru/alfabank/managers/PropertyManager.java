package ru.alfabank.managers;

import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class PropertyManager {
    private static final Properties properties = new Properties();
    private static final ObjectMapper objectMapper = new ObjectMapper();

    static {
        try (InputStream input = PropertyManager.class.getClassLoader().getResourceAsStream("application.properties")) {
            if (input == null) {
                throw new IOException("Unable to find properties file: application.properties");
            }
            properties.load(input);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load properties", e);
        }
    }

    public static String getPropertyValueByKey(String key) {
        String value = properties.getProperty(key);
        while (value.contains("${")) {
            int startIndex = value.indexOf("${");
            int endIndex = value.indexOf("}", startIndex);

            if (startIndex != -1 && endIndex != -1) {
                String placeholderKey = value.substring(startIndex + 2, endIndex);
                String replacement = properties.getProperty(placeholderKey);
                if (replacement != null) {
                    value = value.replace("${" + placeholderKey + "}", replacement);
                }
            }
        }
        return value;
    }
}
