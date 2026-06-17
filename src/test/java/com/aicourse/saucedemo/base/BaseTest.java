package com.aicourse.saucedemo.base;

import com.aicourse.saucedemo.config.TestConfig;
import com.codeborne.selenide.Configuration;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.chrome.ChromeOptions;

import static com.codeborne.selenide.Selenide.closeWebDriver;

public abstract class BaseTest {

    protected final TestConfig config = TestConfig.getInstance();

    @BeforeEach
    void setUpBrowser() {
        Configuration.baseUrl = config.getBaseUrl();
        Configuration.browser = config.getBrowser();
        Configuration.headless = config.isHeadless();
        Configuration.timeout = config.getTimeoutMs();
        Configuration.pageLoadTimeout = config.getPageLoadTimeoutMs();
        Configuration.browserSize = "1920x1080";
        Configuration.screenshots = true;
        Configuration.savePageSource = true;

        if ("chrome".equalsIgnoreCase(config.getBrowser())) {
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--disable-gpu");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--remote-allow-origins=*");
            Configuration.browserCapabilities = options;
        }
    }

    @AfterEach
    void tearDownBrowser() {
        closeWebDriver();
    }
}
