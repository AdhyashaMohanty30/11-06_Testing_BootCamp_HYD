package com.PractiseTestAutomation.TestCases;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

import com.PractiseTestAutomation.Pages.LoginPractiseTest;

import Helper.BrowserFactory;

public class ExecuteLoginPageTestAutomation {

    @Test
    public void CheckValidUser() {

        WebDriver driver = BrowserFactory.BrowserOptions("chrome", "https://practicetestautomation.com/practice-test-login/");

        LoginPractiseTest loginPage = PageFactory.initElements(driver, LoginPractiseTest.class);
        loginPage.login_EasyCal("student", "Password123");

    }
}