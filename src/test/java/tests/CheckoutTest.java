package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.CheckoutPage;
import pages.LoginPage;
import pages.ProductsPage;

public class CheckoutTest extends BaseTest {

    @Test
    public void completeCheckoutFlowTest() {

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");

        ProductsPage productsPage = new ProductsPage(driver);
        productsPage.addBackpackToCart();

        CartPage cartPage = new CartPage(driver);
        cartPage.openCart();

        CheckoutPage checkoutPage = new CheckoutPage(driver);

        checkoutPage.clickCheckout();

        checkoutPage.enterCheckoutInfo(
                "Yogesh",
                "Kumar",
                "600001"
        );

        checkoutPage.clickContinue();
        System.out.println("URL = " + driver.getCurrentUrl());
        System.out.println("Error = " + checkoutPage.getErrorMessage());
        System.out.println(driver.getCurrentUrl());
        checkoutPage.clickFinish();

        Assert.assertEquals(
                checkoutPage.getSuccessMessage(),
                "Thank you for your order!"
        );
    }
}
