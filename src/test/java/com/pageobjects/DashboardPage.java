package com.pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DashboardPage {
    WebDriver driver;
    //Constructor
    public DashboardPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//li[10]//a[1]")
    WebElement userName;
    @FindBy(linkText = "Logout")
    WebElement logout;
    @FindBy(css = "a[href='/products']")
    WebElement products;

    public String getUserName()
    {
        return userName.getText();
    }
    public void clickLogout()
    {
        logout.click();
    }
    public void clickProducts()
    {
        products.click();
    }
}
