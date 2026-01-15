package config;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

/**
 * Configuration Reader utility class
 * Reads properties from testdata.properties file
 */
public class ConfigReader {

    private static Properties properties;
    private static final String CONFIG_PATH = "Properties/testdata.properties";

    static {
        try {
            properties = new Properties();
            FileInputStream inputStream = new FileInputStream(CONFIG_PATH);
            properties.load(inputStream);
            inputStream.close();
        } catch (IOException e) {
            throw new RuntimeException("Failed to load configuration file: " + CONFIG_PATH, e);
        }
    }

    public static String getProperty(String key) {
        String value = properties.getProperty(key);
        if (value == null) {
            throw new RuntimeException("Property not found: " + key);
        }
        return value.trim();
    }

    public static String getProperty(String key, String defaultValue) {
        return properties.getProperty(key, defaultValue).trim();
    }

    public static int getIntProperty(String key) {
        return Integer.parseInt(getProperty(key));
    }

    public static boolean getBooleanProperty(String key) {
        return Boolean.parseBoolean(getProperty(key));
    }

    // Convenience methods for common properties
    public static String getBaseUrl() {
        return getProperty("base.url");
    }

    public static String getLoginUrl() {
        return getProperty("login.url");
    }

    public static String getEmployeeListUrl() {
        return getProperty("employee.list.url");
    }

    public static String getValidEmail() {
        return getProperty("valid.email");
    }

    public static String getValidPassword() {
        return getProperty("valid.password");
    }

    public static String getInvalidEmail() {
        return getProperty("invalid.email");
    }

    public static String getInvalidPassword() {
        return getProperty("invalid.password");
    }

    public static int getImplicitWait() {
        return getIntProperty("implicit.wait");
    }

    public static int getExplicitWait() {
        return getIntProperty("explicit.wait");
    }

    public static boolean isHeadless() {
        return getBooleanProperty("headless");
    }
}
