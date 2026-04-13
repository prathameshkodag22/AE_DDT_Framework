package com.testcases;

import com.pageobjects.*;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.IOException;

public class TC_RegisterAndLogin extends BaseClass {
    @Test(enabled = false)
    public void registration(){

        HomePage homePage = new HomePage(driver);
        homePage.clickSignup();
        logger.info("click Signup link");
        SignUpLoginPage  signUpLoginPage = new SignUpLoginPage(driver);
        String name = signUpLoginPage.createName("Johnny Cena");
        logger.info("User entered name "+ name);
        signUpLoginPage.createEmail("johnce@yahoo.com");
        logger.info("User entered email");
        signUpLoginPage.clickSignUpButton();
        logger.info("click Signup button");

        //object for AccountCreation Page
        AccountCreation accCreation = new AccountCreation(driver);
        accCreation.clickTitleMr();
        accCreation.enterName("John Morris");
        accCreation.enterPassword("john@123");
        accCreation.enterFirstName("Akshay");
        accCreation.enterLastName("Kali");
        accCreation.enterAddress("Parel, Mumbai");
        accCreation.selectCountry("Canada");
        accCreation.enterState("Maharashtra");
        accCreation.enterCity("Mumbai");
        accCreation.enterZipcode("415265");
        accCreation.enterMobileNumber("7894566230");
        logger.info("Entered user details on account information page");
        accCreation.clickCreateAccountButton();
        logger.info("clicked on Create account button");

        AccountVerification accVerify = new AccountVerification(driver);
        String verify = accVerify.getVerifyText();
        Assert.assertEquals(verify, "ACCOUNT CREATED!");
        logger.info("Account created successfully");
    }
    @Test
    public void verifyLogin() throws IOException {

        HomePage homePage = new HomePage(driver);
        homePage.clickSignup();
        logger.info("clicked Signup link");

        SignUpLoginPage login = new SignUpLoginPage(driver);
        login.enterLoginEmail("dhg@gmail.com");
        login.enterLoginPwd("Admin@123");
        logger.info("Login Credentials entered");
        login.clickLoginButton();
        logger.info("clicked Login button");
        DashboardPage dp = new DashboardPage(driver);
        String user = dp.getUserName();
        if(user.equals("Logged in as Edg")) {
            logger.info("Login successful");
            Assert.assertTrue(true);
        } else {
            logger.info("Login Failed");
            Assert.assertTrue(false); // listener will capture screenshot
        }

    }
}