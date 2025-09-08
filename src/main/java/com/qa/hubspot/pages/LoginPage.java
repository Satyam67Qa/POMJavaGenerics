package com.qa.hubspot.pages;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage extends BasePage{
    public LoginPage(WebDriver driver, WebDriverWait webDriverWait) {
        super(driver, webDriverWait);
    }

    //loctors
    By emailID = By.id("username");
    By password = By.id("current-password");
    By Next = By.id("loginBtn");
    By login = By.id("loginBtn");

    By code = By.id("code");

   // actions
    public  String getLoginPageTitle(){
        return driver.getTitle();
    }
    public void dologin(String username, String pwd) throws InterruptedException {
        doSendkeys(emailID,username);
        doClick(Next);
        Thread.sleep(5000);
        doSendkeys(password,pwd);
        doClick(login);
        Thread.sleep(5000);
       // doClick();


    }

}
