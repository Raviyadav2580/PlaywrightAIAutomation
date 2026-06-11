package com.automation.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class LoginPage {

    private static final String LOGIN_URL =
            "http://192.168.29.50/ClientModule45/Login.aspx?SessionEnded=true";

    private final Page page;

    public LoginPage(Page page) {
        this.page = page;
    }

    public LoginPage navigate() {

        System.out.println("Navigating to Login Page");

        page.navigate(LOGIN_URL);
        page.waitForLoadState();

        System.out.println("Current URL : " + page.url());
        System.out.println("Page Title  : " + page.title());

        return this;
    }

    public LoginPage enterLoginId(String loginId) {

        System.out.println("Entering Login ID");

        Locator loginIdField = page.getByRole(
                AriaRole.TEXTBOX,
                new Page.GetByRoleOptions()
                        .setName("Enter the login ID")
        );

        loginIdField.waitFor();
        loginIdField.fill(loginId);

        return this;
    }

    public LoginPage enterPassword(String password) {

        System.out.println("Entering Password");

        Locator passwordField = page.getByRole(
                AriaRole.TEXTBOX,
                new Page.GetByRoleOptions()
                        .setName("Enter the password")
        );

        passwordField.waitFor();
        passwordField.fill(password);

        return this;
    }

    public LoginPage enterFacilityId(String facilityId) {

        System.out.println("Entering Facility ID");

        Locator facilityIdField = page.getByRole(
                AriaRole.TEXTBOX,
                new Page.GetByRoleOptions()
                        .setName("Enter the facility ID")
        );

        facilityIdField.waitFor();
        facilityIdField.fill(facilityId);

        return this;
    }

    public LoginPage clickLogin() {

        System.out.println("Clicking Login");


        page.locator("#submit").click();

        return this;


    }

    public LoginPage clickClose() {

        System.out.println("Clicking Close");

        page.locator("#close").click();

        return this;
    }

    public LoginPage login(String loginId,
                           String password,
                           String facilityId) {

        enterLoginId(loginId);
        enterPassword(password);
        enterFacilityId(facilityId);
        clickLogin();

        return this;
    }
}