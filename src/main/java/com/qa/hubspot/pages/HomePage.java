package com.qa.hubspot.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage extends BasePage{
    public HomePage(WebDriver driver, WebDriverWait webDriverWait) {
        super(driver, webDriverWait);
    }
   // locator
    By header = By.className("private-Page__title");

    // Page action

    public String getHomePageTitle(){
        return driver.getTitle();
    }
    public String getHomePageHeader(){
       return doGetText(header);

    }
}

