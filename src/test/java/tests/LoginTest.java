package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;

public class LoginTest extends BaseTest {

    private static final String VALID_EMAIL = "qa.tester@example.com";
    private static final String VALID_PASSWORD = "Qa1234";

    private static final String INVALID_PASSWORD = "Wrong123";
    private static final String UNREGISTERED_EMAIL =
            "unregistered.qa@example.com";

    // TC-AUTH-LOGIN-001
    // Login with valid credentials
    @Test
    public void loginWithValidCredentials() {

        LoginPage loginPage = new LoginPage(driver);

        loginPage.login(VALID_EMAIL, VALID_PASSWORD);

        Assert.assertFalse(
                loginPage.isLoginPageDisplayed(),
                "User should be redirected after successful login."
        );
    }

    // TC-AUTH-LOGIN-002
    // Login with an incorrect password
    @Test
    public void loginWithIncorrectPassword() {

        LoginPage loginPage = new LoginPage(driver);

        loginPage.login(VALID_EMAIL, INVALID_PASSWORD);

        Assert.assertTrue(
                loginPage.isLoginPageDisplayed(),
                "User should remain on the login page."
        );
    }

    // TC-AUTH-LOGIN-003
    // Login with an unregistered email
    @Test
    public void loginWithUnregisteredEmail() {

        LoginPage loginPage = new LoginPage(driver);

        loginPage.login(UNREGISTERED_EMAIL, VALID_PASSWORD);

        Assert.assertTrue(
                loginPage.isLoginPageDisplayed(),
                "Unregistered user should not be able to log in."
        );
    }

    // TC-AUTH-LOGIN-004
    // Login without an email
    @Test
    public void loginWithoutEmail() {

        LoginPage loginPage = new LoginPage(driver);

        loginPage.enterPassword(VALID_PASSWORD);
        loginPage.clickLoginButton();

        Assert.assertTrue(
                loginPage.isLoginPageDisplayed(),
                "Login should not succeed without an email."
        );
    }

    // TC-AUTH-LOGIN-005
    // Login without a password
    @Test
    public void loginWithoutPassword() {

        LoginPage loginPage = new LoginPage(driver);

        loginPage.enterEmail(VALID_EMAIL);
        loginPage.clickLoginButton();

        Assert.assertTrue(
                loginPage.isLoginPageDisplayed(),
                "Login should not succeed without a password."
        );
    }

    // TC-AUTH-LOGIN-006
    // Login with both fields empty
    @Test
    public void loginWithBothFieldsEmpty() {

        LoginPage loginPage = new LoginPage(driver);

        loginPage.clickLoginButton();

        Assert.assertTrue(
                loginPage.isLoginPageDisplayed(),
                "Login should not succeed when both fields are empty."
        );
    }
}









