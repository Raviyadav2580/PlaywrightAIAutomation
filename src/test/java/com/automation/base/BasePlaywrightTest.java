package com.automation.base;

import com.applitools.eyes.BatchInfo;
import com.applitools.eyes.EyesRunner;
import com.applitools.eyes.RectangleSize;
import com.applitools.eyes.TestResultsSummary;
import com.applitools.eyes.config.Configuration;
import com.applitools.eyes.playwright.ClassicRunner;
import com.automation.factory.BrowserFactory;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

public abstract class BasePlaywrightTest {

    protected static final String APP_NAME = "Client Module 45";

    protected static final RectangleSize VIEWPORT =
            new RectangleSize(1280, 720);

    private static Playwright playwright;
    protected static BrowserFactory browserFactory;

    protected static EyesRunner runner;
    protected static Configuration eyesConfig;

    protected Browser browser;
    protected Page page;

    @BeforeClass(alwaysRun = true)
    public void setUpSuite() {

        System.out.println("BeforeClass - Start");

        playwright = Playwright.create();
        System.out.println("Playwright Created");

        browserFactory = new BrowserFactory(playwright);
        System.out.println("BrowserFactory Created");

        runner = new ClassicRunner();

        BatchInfo batch =
                new BatchInfo("Client Module 45 - Login Suite");

        eyesConfig = new Configuration();
        eyesConfig.setApiKey("5IFd5M8Ugbqx9NB6RnUU0NbismeU04ZK1o6bIXRfys0110");
        eyesConfig.setBatch(batch);

        System.out.println("Applitools Config Ready");
    }

    @AfterClass(alwaysRun = true)
    public void tearDownSuite() {

        if (playwright != null) {
            playwright.close();
        }

        if (runner != null) {
            TestResultsSummary results = runner.getAllTestResults();
            System.out.println(results);
        }
    }
}