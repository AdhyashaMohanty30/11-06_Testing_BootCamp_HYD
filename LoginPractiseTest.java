package com.PractiseTestAutomation.Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPractiseTest {

    WebDriver driver;

    public LoginPractiseTest(WebDriver driver) {
        this.driver = driver;
    }

    @FindBy(xpath = "//input[@id='username']")
    WebElement Username;

    @FindBy(xpath = "//input[@id='password']")
    WebElement password;

    @FindBy(xpath = "//button[@id='submit']")
    WebElement submit;

    public void login_EasyCal(String uname, String pass) {

        Username.sendKeys(uname);
        password.sendKeys(pass);
        submit.click();
    }
}
