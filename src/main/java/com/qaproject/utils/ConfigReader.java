package com.qaproject.utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

/**
 * Reads test configuration from config.properties.
 * Single instance loaded once at startup.
 */
public class ConfigReader {

    private static final Properties properties = new Properties();
    private static final String CONFIG_PATH = "src/main/resources/config.properties";

    static {
        try (FileInputStream fis = new FileInputStream(CONFIG_PATH)) {
            properties.load(fis);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load config.properties: " + e.getMessage(), e);
        }
    }

    public static String get(String key) {
        String value = properties.getProperty(key);
        if (value == null) {
            throw new RuntimeException("Property '" + key + "' not found in config.properties");
        }
        return value.trim();
    }

    public static String getBaseUrl()            { return get("base.url"); }
    public static String getValidUsername()       { return get("valid.username"); }
    public static String getValidPassword()       { return get("valid.password"); }
    public static String getLockedUsername()      { return get("locked.username"); }
    public static String getBrowser()             { return get("browser"); }
    public static boolean isHeadless()            { return Boolean.parseBoolean(get("headless")); }
    public static int getImplicitWait()           { return Integer.parseInt(get("implicit.wait")); }
    public static int getPageLoadTimeout()        { return Integer.parseInt(get("page.load.timeout")); }
    public static boolean screenshotOnFailure()   { return Boolean.parseBoolean(get("screenshot.on.failure")); }
    public static String getReportPath()          { return get("report.path"); }
}
