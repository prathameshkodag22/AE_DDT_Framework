package com.pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class AccountCreation {

    WebDriver driver;
    //Constructor
    public AccountCreation(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }
    //Identify webelements
    //Account Information
    @FindBy(id = "id_gender1")
    WebElement titleMr;
    @FindBy(id = "name")
    WebElement custName;
    @FindBy(id = "email")
    WebElement email;
    @FindBy(id = "password")
    WebElement password;

    //Address Information
    @FindBy(id = "first_name")
    WebElement addFirstName;
    @FindBy(id = "last_name")
    WebElement addLastName;
    @FindBy(id = "address1")
    WebElement address1;
    @FindBy(id = "country")
    WebElement country;
    @FindBy(id = "state")
    WebElement state;
    @FindBy(id = "city")
    WebElement city;
    @FindBy(id = "zipcode")
    WebElement zipcode;
    @FindBy(id = "mobile_number")
    WebElement mobileNumber;
    @FindBy(xpath = "//button[@data-qa='create-account']")
    WebElement createAccountButton;

    //Action to be performed
    public void clickTitleMr(){
        titleMr.click();
    }
    public void enterName(String name){
        custName.clear();
        custName.sendKeys(name);
    }
//    public void enterEmail(String email){
        //        Forbidden
//    }
    public void enterPassword(String pass){
        password.sendKeys(pass);
    }

    //Action on Address Information
    public void enterFirstName(String firstName){
        addFirstName.sendKeys(firstName);
    }
    public void enterLastName(String lastName){
        addLastName.sendKeys(lastName);
    }
    public void enterAddress(String address){
        address1.sendKeys(address);
    }
    public void selectCountry(String text){
        Select countrySelect = new Select(country);
        countrySelect.selectByVisibleText(text);
    }
    public void enterState(String text){
        state.sendKeys(text);
    }
    public void enterCity(String text){
        city.sendKeys(text);
    }
    public void enterZipcode(String code){
        zipcode.sendKeys(code);
    }
    public void enterMobileNumber(String number){
        mobileNumber.sendKeys(number);
    }
    public void clickCreateAccountButton(){
        createAccountButton.click();
    }

}
