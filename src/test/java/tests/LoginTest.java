
package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;

public class LoginTest extends BaseTest {

    @Test
    public void validLoginTest() {

        LoginPage loginPage = new LoginPage(driver);

        loginPage.login("standard_user", "secret_sauce");

        System.out.println(driver.getCurrentUrl());

        Assert.assertTrue(
                driver.getCurrentUrl().contains("inventory"),
                "Login Failed"
        );
    }
    @Test
    public void invalidPasswordTest() {

        LoginPage loginPage = new LoginPage(driver);

        loginPage.login("standard_user", "wrong_password");

        Assert.assertTrue(
                loginPage.getErrorMessage().contains("Username and password do not match"),
                "Error message not displayed"
        );
    }
    @Test
    public void emptyFieldsTest() {

        LoginPage loginPage = new LoginPage(driver);

        loginPage.login("", "");

        Assert.assertTrue(
                loginPage.getErrorMessage().contains("Username is required"),
                "Required field validation failed"
        );
    }
    @Test
    public void lockedUserTest() {

        LoginPage loginPage = new LoginPage(driver);

        loginPage.login("locked_out_user", "secret_sauce");

        Assert.assertTrue(
                loginPage.getErrorMessage().contains("locked out"),
                "Locked user validation failed"
        );
    }
    @Test
    public void sqlInjectionTest() {

        LoginPage loginPage = new LoginPage(driver);

        loginPage.login("' OR 1=1 --", "' OR 1=1 --");

        Assert.assertTrue(
                loginPage.getErrorMessage().length() > 0,
                "Application accepted invalid credentials"
        );
    }
}