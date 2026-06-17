package com.aicourse.saucedemo.config;

import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.util.Properties;

public final class TestConfig {

    private static final TestConfig INSTANCE = new TestConfig();

    private final Properties properties = new Properties();

    private TestConfig() {
        loadClasspathFile("config.properties");
        loadClasspathFile("config-local.properties");
        overrideFromSystemProperty("base.url");
        overrideFromSystemProperty("browser");
        overrideFromSystemProperty("headless");
        overrideFromSystemProperty("timeout.ms");
        overrideFromSystemProperty("page.load.timeout.ms");
        overrideFromSystemProperty("username");
        overrideFromSystemProperty("password");
        overrideFromSystemProperty("locked.username");
    }

    public static TestConfig getInstance() {
        return INSTANCE;
    }

    public String getBaseUrl() {
        String url = required("base.url");
        return url.endsWith("/") ? url.substring(0, url.length() - 1) : url;
    }

    public String getBrowser() {
        return required("browser");
    }

    public boolean isHeadless() {
        return Boolean.parseBoolean(required("headless"));
    }

    public long getTimeoutMs() {
        return Long.parseLong(required("timeout.ms"));
    }

    public long getPageLoadTimeoutMs() {
        return Long.parseLong(required("page.load.timeout.ms"));
    }

    public String getUsername() {
        return required("username");
    }

    public String getPassword() {
        return required("password");
    }

    public String getLockedUsername() {
        return required("locked.username");
    }

    private void loadClasspathFile(String fileName) {
        try (InputStream inputStream = TestConfig.class.getClassLoader().getResourceAsStream(fileName)) {
            if (inputStream != null) {
                properties.load(inputStream);
            }
        } catch (IOException e) {
            throw new UncheckedIOException("Failed to load " + fileName, e);
        }
    }

    private void overrideFromSystemProperty(String key) {
        String value = System.getProperty(key);
        if (value != null && !value.isBlank()) {
            properties.setProperty(key, value);
        }
    }

    private String required(String key) {
        String value = properties.getProperty(key);
        if (value == null || value.isBlank()) {
            throw new IllegalStateException("Missing required property: " + key);
        }
        return value.trim();
    }
}
