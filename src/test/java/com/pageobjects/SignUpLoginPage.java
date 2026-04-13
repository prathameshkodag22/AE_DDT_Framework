package com.pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SignUpLoginPage {
    WebDriver driver;
    //Constructor
    public SignUpLoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }
    //Identify Register elements
    @FindBy(name = "name")
    WebElement enterName;
    @FindBy(xpath = "//input[@data-qa='signup-email']")
    WebElement enterEmail;
    @FindBy(css = "button[data-qa='signup-button']")
    WebElement signUpButton;
    @FindBy(css = "input[data-qa='login-email']")
    WebElement loginEmail;
    @FindBy(css = "input[data-qa='login-password']")
    WebElement loginPassword;
    @FindBy(css = "button[data-qa='login-button']")
    WebElement loginButton;

    //Action on elements

    public String createName(String name)
    {
        enterName.sendKeys(name);
        return name;
    }
    public void createEmail(String email)
    {
        enterEmail.sendKeys(email);
    }
    public void  clickSignUpButton()
    {
        signUpButton.click();
    }

    //Action On Login elements
    public void enterLoginEmail(String email)
    {
        loginEmail.sendKeys(email);
    }
    public void enterLoginPwd(String password){
        loginPassword.sendKeys(password);
    }
    public void clickLoginButton()
    {
        loginButton.click();
    }
}
