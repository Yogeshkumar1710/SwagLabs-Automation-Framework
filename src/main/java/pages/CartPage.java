package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage {

    WebDriver driver;

    public CartPage(WebDriver driver) {
        this.driver = driver;
    }

    By cartIcon = By.className("shopping_cart_link");

    By cartItems = By.className("cart_item");
    By removeBackpackBtn = By.id("remove-sauce-labs-backpack");
    public void openCart() {
        driver.findElement(cartIcon).click();
    }

    public int getCartItemCount() {
        return driver.findElements(cartItems).size();
    }
    public void removeBackpack() {
        driver.findElement(removeBackpackBtn).click();
    }
    public boolean isCartEmpty() {

        return driver.findElements(cartItems).isEmpty();
    }
}