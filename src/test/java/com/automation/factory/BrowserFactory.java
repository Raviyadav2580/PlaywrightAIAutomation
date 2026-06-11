package com.automation.factory;

import com.microsoft.playwright.*;

public class BrowserFactory {

    private final Playwright playwright;

    public static final String CHROMIUM = "chromium";
    public static final String FIREFOX = "firefox";
    public static final String WEBKIT = "webkit";

    public BrowserFactory(Playwright playwright) {
        this.playwright = playwright;
    }

    public Browser launch(String browserType) {

        System.out.println("Launching browser: " + browserType);

        switch (browserType.toLowerCase()) {

            case CHROMIUM:
                return playwright.chromium().launch(
                        new BrowserType.LaunchOptions().setHeadless(false)
                );

            case FIREFOX:
                return playwright.firefox().launch(
                        new BrowserType.LaunchOptions().setHeadless(false)
                );

            case WEBKIT:
                return playwright.webkit().launch(
                        new BrowserType.LaunchOptions().setHeadless(false)
                );

            default:
                throw new RuntimeException("Invalid browser: " + browserType);
        }
    }
}