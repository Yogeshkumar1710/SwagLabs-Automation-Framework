package pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import java.util.List;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.WebElement;
import java.util.ArrayList;
import java.util.List;
    public class ProductsPage {

        WebDriver driver;

        public ProductsPage(WebDriver driver) {
            this.driver = driver;
        }

        By products = By.className("inventory_item");
        By backpackAddBtn = By.id("add-to-cart-sauce-labs-backpack");
        By cartBadge = By.className("shopping_cart_badge");
        By bikeLightAddBtn = By.id("add-to-cart-sauce-labs-bike-light");
        By boltTshirtAddBtn = By.id("add-to-cart-sauce-labs-bolt-t-shirt");
        By sortDropdown = By.className("product_sort_container");
        By productPrices = By.className("inventory_item_price");


        public int getProductCount() {
            return driver.findElements(products).size();
        }

        public void addBackpackToCart() {
            driver.findElement(backpackAddBtn).click();
        }

        public String getCartCount() {
            return driver.findElement(cartBadge).getText();
        }
        public void addBikeLightToCart() {
            driver.findElement(bikeLightAddBtn).click();
        }

        public void addBoltTshirtToCart() {
            driver.findElement(boltTshirtAddBtn).click();
        }
        public void sortLowToHigh() {

            Select select = new Select(
                    driver.findElement(sortDropdown)
            );

            select.selectByVisibleText("Price (low to high)");
        }
        public void sortHighToLow() {

            Select select = new Select(
                    driver.findElement(sortDropdown)
            );

            select.selectByVisibleText("Price (high to low)");
        }
        public String getSelectedSortOption() {

            Select select = new Select(
                    driver.findElement(sortDropdown)
            );

            return select.getFirstSelectedOption().getText();
        }
        public List<Double> getAllProductPrices() {

            List<WebElement> priceElements =
                    driver.findElements(productPrices);

            List<Double> prices = new ArrayList<>();

            for(WebElement price : priceElements) {

                String value =
                        price.getText().replace("$", "");

                prices.add(Double.parseDouble(value));
            }

            return prices;
        }
    }