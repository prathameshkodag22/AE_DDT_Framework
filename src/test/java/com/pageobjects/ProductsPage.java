package com.pageobjects;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProductsPage {
    WebDriver driver;
    public ProductsPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }
    @FindBy(css = "input[name='search']")
    WebElement search;
    @FindBy(css = "button.btn.btn-default.btn-lg")
    WebElement searchButton;
    @FindBy(css = "a[href='/product_details/2']")
    WebElement viewProduct;

    public void enterProductName(String productName)
    {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", search);
        search.sendKeys(productName);
    }
    public void clickSearchButton() {
        searchButton.click();
    }
    public void clickViewProduct() {
        viewProduct.click();
    }
}
