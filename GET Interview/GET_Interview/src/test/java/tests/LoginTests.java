package tests;

import config.ConfigReader;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.LoginPage;

/**
 * LoginTests - Test class for Login functionality
 * Tests various login scenarios including valid/invalid credentials
 */
public class LoginTests extends BaseTest {

    private LoginPage loginPage;

    @BeforeMethod
    public void setUpLoginPage() {
        loginPage = new LoginPage(driver);
        loginPage.navigateToLoginPage();
    }

    // ==================== POSITIVE TEST CASES ====================

    @Test(priority = 1, description = "Verify login with valid credentials")
    public void testLoginWithValidCredentials() {
        Reporter.log("Step 1: Enter valid email");
        loginPage.enterEmail(ConfigReader.getValidEmail());

        Reporter.log("Step 2: Enter valid password");
        loginPage.enterPassword(ConfigReader.getValidPassword());

        Reporter.log("Step 3: Click Login button");
        loginPage.clickLoginButton();

        Reporter.log("Step 4: Verify successful login");
        Assert.assertTrue(loginPage.isLoginSuccessful(),
                "Login should be successful with valid credentials");
    }

    @Test(priority = 2, description = "Verify login page elements are displayed")
    public void testLoginPageElementsDisplayed() {
        Reporter.log("Verify email field is displayed");
        Assert.assertTrue(loginPage.isEmailFieldDisplayed(),
                "Email field should be displayed");

        Reporter.log("Verify password field is displayed");
        Assert.assertTrue(loginPage.isPasswordFieldDisplayed(),
                "Password field should be displayed");

        Reporter.log("Verify login button is displayed");
        Assert.assertTrue(loginPage.isLoginButtonDisplayed(),
                "Login button should be displayed");
    }

    // ==================== NEGATIVE TEST CASES ====================

    @Test(priority = 3, description = "Verify login with invalid email")
    public void testLoginWithInvalidEmail() {
        Reporter.log("Step 1: Enter invalid email");
        loginPage.enterEmail("invalid@email.com");

        Reporter.log("Step 2: Enter valid password");
        loginPage.enterPassword(ConfigReader.getValidPassword());

        Reporter.log("Step 3: Click Login button");
        loginPage.clickLoginButton();

        Reporter.log("Step 4: Verify error message is displayed");
        // User should remain on login page or see error
        loginPage.sleep(2000);
        Assert.assertTrue(loginPage.isOnLoginPage() || loginPage.isErrorMessageDisplayed(),
                "Should show error or remain on login page with invalid email");
    }

    @Test(priority = 4, description = "Verify login with invalid password")
    public void testLoginWithInvalidPassword() {
        Reporter.log("Step 1: Enter valid email");
        loginPage.enterEmail(ConfigReader.getValidEmail());

        Reporter.log("Step 2: Enter invalid password");
        loginPage.enterPassword("WrongPassword123!");

        Reporter.log("Step 3: Click Login button");
        loginPage.clickLoginButton();

        Reporter.log("Step 4: Verify error message is displayed");
        loginPage.sleep(2000);
        Assert.assertTrue(loginPage.isOnLoginPage() || loginPage.isErrorMessageDisplayed(),
                "Should show error or remain on login page with invalid password");
    }

    @Test(priority = 5, description = "Verify login with blank email")
    public void testLoginWithBlankEmail() {
        Reporter.log("Step 1: Leave email blank");
        Reporter.log("Step 2: Enter valid password");
        loginPage.enterPassword(ConfigReader.getValidPassword());

        Reporter.log("Step 3: Click Login button");
        loginPage.clickLoginButton();

        Reporter.log("Step 4: Verify validation error or still on login page");
        loginPage.sleep(1000);
        Assert.assertTrue(loginPage.isOnLoginPage(),
                "Should remain on login page when email is blank");
    }

    @Test(priority = 6, description = "Verify login with blank password")
    public void testLoginWithBlankPassword() {
        Reporter.log("Step 1: Enter valid email");
        loginPage.enterEmail(ConfigReader.getValidEmail());

        Reporter.log("Step 2: Leave password blank");
        Reporter.log("Step 3: Click Login button");
        loginPage.clickLoginButton();

        Reporter.log("Step 4: Verify validation error or still on login page");
        loginPage.sleep(1000);
        Assert.assertTrue(loginPage.isOnLoginPage(),
                "Should remain on login page when password is blank");
    }

    @Test(priority = 7, description = "Verify login with both fields blank")
    public void testLoginWithBothFieldsBlank() {
        Reporter.log("Step 1: Leave email blank");
        Reporter.log("Step 2: Leave password blank");
        Reporter.log("Step 3: Click Login button");
        loginPage.clickLoginButton();

        Reporter.log("Step 4: Verify still on login page");
        loginPage.sleep(1000);
        Assert.assertTrue(loginPage.isOnLoginPage(),
                "Should remain on login page when both fields are blank");
    }

    @Test(priority = 8, description = "Verify login with invalid email format")
    public void testLoginWithInvalidEmailFormat() {
        Reporter.log("Step 1: Enter invalid email format");
        loginPage.enterEmail("invalidemail");

        Reporter.log("Step 2: Enter valid password");
        loginPage.enterPassword(ConfigReader.getValidPassword());

        Reporter.log("Step 3: Click Login button");
        loginPage.clickLoginButton();

        Reporter.log("Step 4: Verify error or validation message");
        loginPage.sleep(1000);
        Assert.assertTrue(loginPage.isOnLoginPage(),
                "Should remain on login page with invalid email format");
    }

    @Test(priority = 9, description = "Verify login with both invalid credentials")
    public void testLoginWithBothInvalidCredentials() {
        Reporter.log("Step 1: Enter invalid email");
        loginPage.enterEmail(ConfigReader.getInvalidEmail());

        Reporter.log("Step 2: Enter invalid password");
        loginPage.enterPassword(ConfigReader.getInvalidPassword());

        Reporter.log("Step 3: Click Login button");
        loginPage.clickLoginButton();

        Reporter.log("Step 4: Verify error message is displayed");
        loginPage.sleep(2000);
        Assert.assertTrue(loginPage.isOnLoginPage() || loginPage.isErrorMessageDisplayed(),
                "Should show error or remain on login page with invalid credentials");
    }

    // ==================== SECURITY TEST CASES ====================

    @Test(priority = 10, description = "Verify SQL injection prevention in login")
    public void testSqlInjectionPrevention() {
        Reporter.log("Step 1: Enter SQL injection attempt in email");
        loginPage.enterEmail("' OR '1'='1");

        Reporter.log("Step 2: Enter SQL injection attempt in password");
        loginPage.enterPassword("' OR '1'='1");

        Reporter.log("Step 3: Click Login button");
        loginPage.clickLoginButton();

        Reporter.log("Step 4: Verify login is not successful");
        loginPage.sleep(2000);
        Assert.assertTrue(loginPage.isOnLoginPage() || loginPage.isErrorMessageDisplayed(),
                "SQL injection should not allow login");
    }
}
