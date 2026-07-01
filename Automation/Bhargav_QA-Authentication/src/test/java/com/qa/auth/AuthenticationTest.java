package com.qa.auth;

import com.qa.auth.pages.LoginPage;
import com.qa.auth.pages.MyAccountPage;
import com.qa.auth.pages.RegisterPage;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Automated authentication test suite for Demo Web Shop.
 * Covers user registration, duplicate email validation,
 * login, invalid login, and protected page access.
 */

public class AuthenticationTest extends BaseTest {

    // Common password used for registration and login tests
    private static final String PASSWORD = "QAAutomation@2026";

    // Generates a unique email address for every test execution
    private String generateUniqueEmail() {
        return "bhargav.qa" + System.currentTimeMillis() + "@example.com";
    }

    @Test(description = "Verify user registration with valid details")
    public void verifyUserRegistration() {

        RegisterPage registrationPage = new RegisterPage(driver);

        registrationPage.open(BASE_URL);
        registrationPage.register("Bhargav", "MU",
                generateUniqueEmail(), PASSWORD, PASSWORD);

        Assert.assertTrue(
                registrationPage.isRegistrationSuccessful(),
                "Expected registration to complete successfully."
        );
    }

    @Test(description = "Verify registration is rejected for duplicate email")
    public void verifyDuplicateEmailValidation()  {

        String email = generateUniqueEmail();

        RegisterPage registrationPage = new RegisterPage(driver);

        // Register a new user
        registrationPage.open(BASE_URL);
        registrationPage.register("Automation", "Tester",
                email, PASSWORD, PASSWORD);

        // Attempt to register again using the same email address
        registrationPage.open(BASE_URL);
        registrationPage.register("Automation", "Tester",
                email, PASSWORD, PASSWORD);

        String error = registrationPage.getValidationErrorText();

        Assert.assertTrue(
                error.toLowerCase().contains("already exist"),
                "Expected duplicate email validation message."
        );
    }

    @Test(description = "Verify login with valid credentials")
    public void verifyValidUserLogin() {

        String email = generateUniqueEmail();

        RegisterPage registrationPage = new RegisterPage(driver);

        registrationPage.open(BASE_URL);
        registrationPage.register("QA", "Engineer",
                email, PASSWORD, PASSWORD);

        LoginPage signInPage = new LoginPage(driver);

        signInPage.open(BASE_URL);
        signInPage.login(email, PASSWORD);

        Assert.assertTrue(
                signInPage.isLoggedIn(),
                "Expected the user to be logged in with valid credentials."
        );
    }

    @Test(description = "Verify login fails with an invalid password")
    public void verifyInvalidPasswordLogin() {

        String email = generateUniqueEmail();

        RegisterPage registrationPage = new RegisterPage(driver);

        registrationPage.open(BASE_URL);
        registrationPage.register("Demo", "User",
                email, PASSWORD, PASSWORD);

        LoginPage signInPage = new LoginPage(driver);

        // Demo Web Shop automatically signs in the user after registration.
        // Log out before verifying the invalid login scenario.
        if (signInPage.isLoggedIn()) {
            signInPage.logout();
        }

        signInPage.open(BASE_URL);
        signInPage.login(email, "IncorrectPassword99");

        Assert.assertFalse(
                signInPage.isLoggedIn(),
                "User should not be able to log in with an invalid password."
        );
    }

    @Test(description = "Verify protected page redirects unauthenticated users to the login page")
    public void verifyProtectedPageRedirectsToLogin() {

        MyAccountPage accountPage = new MyAccountPage(driver);

        // Attempt to access a protected page without authentication
        accountPage.openDirectly(BASE_URL);

        Assert.assertTrue(
                accountPage.isRedirectedToLogin(),
                "Expected unauthenticated users to be redirected to the login page."
        );
    }
}