package com.qa.hubspot.tests;

import com.qa.hubspot.pages.Page;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.time.Duration;

public class BaseTest {
    public WebDriver webDriver;
    public WebDriverWait webDriverWait;
    public Page page;

    @BeforeMethod
    public void setUp(){
        webDriver= new ChromeDriver();
        webDriverWait = new WebDriverWait(webDriver, Duration.ofSeconds(15));
        webDriver.manage().window().fullscreen();
        webDriver.get("https://app-na2.hubspot.com/login");
        //crte the object of page class : Instantiate page class
        page= new Page(webDriver,webDriverWait);
    }

    @AfterMethod
    public void tearDown(){
       // webDriver.quit();
    }
}
