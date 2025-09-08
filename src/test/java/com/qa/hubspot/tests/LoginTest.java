package com.qa.hubspot.tests;

import com.qa.hubspot.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest{

    @Test(priority = 1, description = "TestNg_description- verify Login Page Title Test")
    public void verifyLoginPageTitleTest(){
    String title = page.getInstance(LoginPage.class).getLoginPageTitle();
    System.out.println("login page title is : "+title);
    Assert.assertEquals(title,"HubSpot Login and Sign in","title is not match");
}
   @Test
    public void verifyLoginTest() throws InterruptedException {
        page.getInstance(LoginPage.class).dologin("satyamsingh28389@gmail.com","Noc@12356789");
   }

}
