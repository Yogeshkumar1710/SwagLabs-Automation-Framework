package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.ProductsPage;
import pages.CartPage;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public class ProductsTest extends BaseTest {

    @Test
    public void verifyProductsLoaded() {

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");

        ProductsPage productsPage = new ProductsPage(driver);

        Assert.assertTrue(
                productsPage.getProductCount() > 0,
                "Products not loaded"
        );
    }
    @Test
    public void addBackpackToCartTest() {

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");

        ProductsPage productsPage = new ProductsPage(driver);

        productsPage.addBackpackToCart();

        Assert.assertEquals(
                productsPage.getCartCount(),
                "1",
                "Cart count incorrect"
        );
    }
    @Test
    public void addMultipleProductsTest() {

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");

        ProductsPage productsPage = new ProductsPage(driver);

        productsPage.addBackpackToCart();
        productsPage.addBikeLightToCart();
        productsPage.addBoltTshirtToCart();

        Assert.assertEquals(
                productsPage.getCartCount(),
                "3",
                "Cart count incorrect"
        );
    }
    @Test
    public void sortLowToHighTest() {

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");

        ProductsPage productsPage = new ProductsPage(driver);

        productsPage.sortLowToHigh();

        Assert.assertEquals(
                productsPage.getSelectedSortOption(),
                "Price (low to high)"
        );
    }
    @Test
    public void verifyPricesSortedLowToHigh() {

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");

        ProductsPage productsPage = new ProductsPage(driver);

        productsPage.sortLowToHigh();

        List<Double> actualPrices =
                productsPage.getAllProductPrices();

        List<Double> expectedPrices =
                new ArrayList<>(actualPrices);

        Collections.sort(expectedPrices);

        Assert.assertEquals(
                actualPrices,
                expectedPrices,
                "Prices are not sorted correctly"
        );
    }
    @Test
    public void verifyItemAddedToCart() {

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");

        ProductsPage productsPage = new ProductsPage(driver);

        productsPage.addBackpackToCart();

        CartPage cartPage = new CartPage(driver);

        cartPage.openCart();

        Assert.assertEquals(
                cartPage.getCartItemCount(),
                1,
                "Cart item count incorrect"
        );
    }
    @Test
    public void removeItemFromCartTest() {

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");

        ProductsPage productsPage = new ProductsPage(driver);

        productsPage.addBackpackToCart();

        CartPage cartPage = new CartPage(driver);

        cartPage.openCart();

        cartPage.removeBackpack();

        Assert.assertTrue(
                cartPage.isCartEmpty(),
                "Cart is not empty"
        );
    }
}