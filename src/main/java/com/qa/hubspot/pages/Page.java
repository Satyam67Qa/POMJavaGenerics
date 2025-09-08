package com.qa.hubspot.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Page {
            public WebDriver driver;
             public WebDriverWait webDriverWait;

             //Base page class const for inilization of inteansce variable
             public Page(WebDriver driver, WebDriverWait webDriverWait){
                this.driver=driver;
                this.webDriverWait=webDriverWait;
             }

             // crt a method with java generics & return a new page
                //using this what ever the class and declared cont in that class ,
             // the new Instance methos return the objedt of that class
            public <TPage extends BasePage> TPage getInstance(Class<TPage> pageClass){
                 try {
                     return pageClass.getDeclaredConstructor(WebDriver.class,WebDriverWait.class)
                             .newInstance(this.driver,this.webDriverWait);
                 }catch (Exception e){
                     e.printStackTrace();
                     return null;
                 }


            }



}
