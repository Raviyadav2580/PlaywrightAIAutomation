package com.automation.tests;

import com.applitools.eyes.playwright.Eyes;
import com.applitools.eyes.playwright.fluent.Target;
import com.automation.base.BasePlaywrightTest;
import com.automation.factory.BrowserFactory;
import com.automation.pages.LoginPage;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.Page;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class LoginTest extends BasePlaywrightTest {

    @DataProvider(name = "browsers", parallel = false)
    public Object[][] browsers() {
        return new Object[][]{
                {BrowserFactory.CHROMIUM},
                {BrowserFactory.FIREFOX},
                {BrowserFactory.WEBKIT}
        };
    }

    @Test(dataProvider = "browsers", description = "Login with valid credentials across browsers")
    public void loginWithValidCredentials(String browserName) {

        System.out.println("Test Started - " + browserName);

        Browser browser = null;
        Page page = null;

        Eyes eyes = null;   // ✅ FIX: ADD THIS LINE

        try {

            // 1. Launch browser
            browser = browserFactory.launch(browserName);

            // 2. Create page
            page = browser.newPage();

            // 3. Create Login Page
            LoginPage loginPage = new LoginPage(page);

            System.out.println("LoginPage Created");

            // 4. Create Eyes
            eyes = new Eyes(runner);
            eyes.setConfiguration(eyesConfig);

            eyes.open(
                    page,
                    APP_NAME,
                    "Login Test - " + browserName,
                    VIEWPORT
            );

            // =========================
            // TEST STEPS
            // =========================

            loginPage.navigate();
            System.out.println("Navigate Completed");

            eyes.check(Target.window()
                    .fully()
                    .withName("Login page - " + browserName));

            loginPage.login("Administrator", "Administrator", "11.1");

            eyes.check(Target.window()
                    .fully()
                    .withName("Post-login page - " + browserName));

            loginPage.clickClose();

            eyes.check(Target.window()
                    .fully()
                    .withName("After close dialog - " + browserName));

            eyes.closeAsync();

        } catch (Exception e) {

            e.printStackTrace();

            if (eyes != null) {
                eyes.abortAsync();
            }

            throw e;

        } finally {

            if (page != null) page.close();
            if (browser != null) browser.close();
        }
    }
}