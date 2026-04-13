package com.pageobjects;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ViewCartPage {
    WebDriver driver;
    public ViewCartPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }
    @FindBy(css = ".btn.btn-default.check_out")
    WebElement checkOutButton;
    public void clickCheckOutButton() {
        checkOutButton.click();
    }
    //CheckOutPage Locators
    @FindBy(linkText = "Place Order")
    WebElement placeOrderButton;
    public void clickPlaceOrderButton() {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", placeOrderButton);
        placeOrderButton.click();
    }
}
