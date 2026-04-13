package com.testcases;

import com.pageobjects.*;
import com.utilities.ReadConfig;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class TC_ProductTest extends BaseClass {
    @Test(priority = 1)
    public void verifySearchProduct() {
        String searchKey = "Tshirt";
        logger.info("Testcase SearchProduct started");
        HomePage homePage = new HomePage(driver);
        homePage.clickSignup();
        SignUpLoginPage login = new SignUpLoginPage(driver);
        login.enterLoginEmail("dhg@gmail.com");
        login.enterLoginPwd("Admin@123");
        logger.info("User entered login credentials");
        login.clickLoginButton();
        logger.info("User clicked on login button");
        DashboardPage dp = new DashboardPage(driver);
        dp.clickProducts();
        logger.info("User clicked on product link");
        ProductsPage pp = new ProductsPage(driver);
        pp.enterProductName(searchKey);
        logger.info("User entered product name in search box "+searchKey);
        pp.clickSearchButton();
        logger.info("User clicked on search box");
        pp.clickViewProduct();
        logger.info("User clicked on view product");
        //Verify searched product

        ProductDetails proDetails = new ProductDetails(driver);
        String actualProduct = proDetails.getProductName(searchKey);

        if (actualProduct.contains(searchKey)) {
            logger.info("Search product test passed");
            Assert.assertTrue(actualProduct.toLowerCase().contains(searchKey.toLowerCase()),
                    "Searched product name does not match expected");

            dp.clickLogout();
        } else {
            logger.info("Search product test failed");
            Assert.fail("Search result did not contain expected product");
        }

    }
    @Test(priority = 2)
    public void buyProduct() {
        logger.info("Testcase BuyProduct started");
        HomePage homePage = new HomePage(driver);
        homePage.clickSignup();
        logger.info("User clicked on Signup link");
        ReadConfig readConfig = new ReadConfig();
        String user = readConfig.getUser();
        String pass = readConfig.getPassword();
        SignUpLoginPage login = new SignUpLoginPage(driver);
        login.enterLoginEmail(user);
        login.enterLoginPwd(pass);
        logger.info("User entered login creds");
        login.clickLoginButton();
        logger.info("User clicked on Login button");
        DashboardPage dp = new DashboardPage(driver);
        dp.clickProducts();
        logger.info("User clicked on products link");
        ProductsPage pp = new ProductsPage(driver);
        pp.enterProductName("tshirt");
        logger.info("User entered product name in search box");
        pp.clickSearchButton();
        logger.info("User clicked on search button");
        pp.clickViewProduct();
        logger.info("User clicked on view product");
        ProductDetails proDetails = new ProductDetails(driver);
        proDetails.enterQuantity(2);
        logger.info("User entered product quantity in search box");
        proDetails.clickAddToCartButton();
        logger.info("User clicked on add to cart button");
        proDetails.clickViewCartButton();
        logger.info("User clicked on View cart link");

        ViewCartPage viewCartPage = new ViewCartPage(driver);
        viewCartPage.clickCheckOutButton();
        logger.info("User clicked on Checkout button");
        viewCartPage.clickPlaceOrderButton();
        logger.info("User clicked on place order button");

        PaymentsPage paymentsPage = new PaymentsPage(driver);
        paymentsPage.enterNameOnCard("Kedar Deshmukh");
        paymentsPage.enterCardNumber("1234 5678 9012 3456");
        paymentsPage.enterCvc("345");
        paymentsPage.enterExpiryMonth("10");
        paymentsPage.enterExpiryYear("2026");
        logger.info("User entered payment details on payments page");
        paymentsPage.clickSubmit();
        logger.info("User clicked on submit button");

    }
}
