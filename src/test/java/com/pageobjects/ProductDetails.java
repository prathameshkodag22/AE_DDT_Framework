package com.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ProductDetails {
    WebDriver driver;

    public ProductDetails(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);

    }
    @FindBy(xpath = "//h2[normalize-space()='Men Tshirt']")
    WebElement verifyProduct;
    @FindBy(css = "button[type='button']")
    WebElement addToCartButton;
    @FindBy(xpath = "//input[@id='quantity']")
    WebElement  quatity;
    @FindBy(xpath ="//u[normalize-space()='View Cart']")
    WebElement viewCart;
//    @FindBy(xpath = "//div[@class='modal-content']")
//    WebElement productAddedPopup;

    public String getProductName(String productName)
    {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(verifyProduct));
        return verifyProduct.getText();
    }
    public void enterQuantity(int quantity) {
        quatity.clear();
        quatity.sendKeys(String.valueOf(quantity));
    }
    public void clickAddToCartButton() {
        addToCartButton.click();
    }
    public void clickViewCartButton() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(8));
        wait.until(ExpectedConditions.elementToBeClickable(viewCart)).click();
    }

}
