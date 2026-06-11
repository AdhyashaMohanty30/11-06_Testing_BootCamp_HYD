package com.ProfileBrightest.TestCases;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

import com.ProfileBrightest.Pages.LoginProfileBrightestTest;

import Helper.BrowserFactory;

public class ExecuteLoginPageProfileBrightest {

    @Test
    public void CheckValidUser() {

        WebDriver driver = BrowserFactory.BrowserOptions("chrome", "https://profile.brightest.org/accounts/signup/");

        LoginProfileBrightestTest loginPage = PageFactory.initElements(driver, LoginProfileBrightestTest.class);
        loginPage.login_EasyCal("test@gmail.com", "Password123");

    }
}
