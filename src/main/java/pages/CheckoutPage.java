package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutPage {

    WebDriver driver;

    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
    }

    By checkoutBtn = By.id("checkout");

    By firstName = By.id("first-name");
    By lastName = By.id("last-name");
    By postalCode = By.id("postal-code");

    By continueBtn = By.id("continue");
    By finishBtn = By.id("finish");
    By errorMessage = By.cssSelector("h3[data-test='error']");
    By successMessage =
            By.className("complete-header");

    public void clickCheckout() {
        driver.findElement(checkoutBtn).click();
    }

    public void enterCheckoutInfo(
            String fName,
            String lName,
            String zip) {

        driver.findElement(firstName).sendKeys(fName);
        driver.findElement(lastName).sendKeys(lName);
        driver.findElement(postalCode).sendKeys(zip);
    }

    public void clickContinue() {
        driver.findElement(continueBtn).click();
    }

    public void clickFinish() {
        driver.findElement(finishBtn).click();
    }

    public String getSuccessMessage() {
        return driver.findElement(successMessage).getText();
    }
    public String getErrorMessage() {

        if(driver.findElements(errorMessage).size() > 0) {
            return driver.findElement(errorMessage).getText();
        }

        return "No Error";
    }
}