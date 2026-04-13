package com.pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PaymentsPage {
    WebDriver driver;
    public ProductsPage productsPage;
    public PaymentsPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }
    @FindBy(css = "input[name='name_on_card']")
    WebElement nameOnCard;
    @FindBy(name = "card_number")
    WebElement cardNumber;
    @FindBy(name = "cvc")
    WebElement cvcNumber;
    @FindBy(name = "expiry_month")
    WebElement expiryMonth;
    @FindBy(name = "expiry_year")
    WebElement expiryYear;
    @FindBy(css = "#submit")
    WebElement submit;

    public void enterNameOnCard(String name) {
        nameOnCard.sendKeys(name);
    }
    public void enterCardNumber(String number) {
        cardNumber.sendKeys(number);
    }
    public void enterCvc(String cvc) {
        cvcNumber.sendKeys(cvc);
    }
    public void enterExpiryMonth(String month) {
        expiryMonth.sendKeys(month);
    }
    public void enterExpiryYear(String year) {
        expiryYear.sendKeys(year);
    }
    public void clickSubmit() {
        submit.click();
    }
}
