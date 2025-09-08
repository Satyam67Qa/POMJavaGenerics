package com.qa.hubspot.tests;

import com.qa.hubspot.pages.HomePage;
import com.qa.hubspot.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class HomeTest extends BaseTest{

    @Test(priority = 1)
    public void verifyTheHomePageTitleTest() throws InterruptedException {
        page.getInstance(LoginPage.class).dologin("satyamsingh28389@gmail.com","Noc@12356789");
        String Title = page.getInstance(HomePage.class).getHomePageTitle();
        System.out.println(Title);
        Assert.assertEquals(Title,"Report Dashboard");
    }

    @Test(priority = 2)
    public void verifyTheHomePageHeaderTest() throws InterruptedException {
        page.getInstance(LoginPage.class).dologin("satyamsingh28389@gmail.com","Noc@12356789");
        String Header = page.getInstance(HomePage.class).getHomePageHeader();
        System.out.println(Header);
        Assert.assertEquals(Header,"Sales Dashboard");


    }
}
