package pages;

import base.BasePage;
import config.ConfigReader;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * LoginPage - Page Object for the Login functionality
 * Contains locators and methods for login operations
 *
 * TODO: Update locators based on actual application elements
 */
public class LoginPage extends BasePage {

    // ==================== LOCATORS ====================
    // TODO: Update these locators based on your application's actual HTML elements

    // Email/Username field - Common patterns: id="email", name="email", type="email"
    private final By emailField = By.cssSelector("input[type='email'], input[name='email'], #email");

    // Password field - Common patterns: id="password", name="password", type="password"
    private final By passwordField = By.cssSelector("input[type='password'], input[name='password'], #password");

    // Login button - Common patterns: type="submit", contains "login" or "sign in"
    private final By loginButton = By.cssSelector("button[type='submit'], input[type='submit'], .login-btn, #login-btn");

    // Error message element
    private final By errorMessage = By.cssSelector(".error-message, .alert-danger, .error, .invalid-feedback");

    // Success/Welcome message after login
    private final By welcomeMessage = By.cssSelector(".welcome-message, .user-name, .logged-in-user");

    // Remember me checkbox
    private final By rememberMeCheckbox = By.cssSelector("input[type='checkbox'], #remember-me");

    // Forgot password link
    private final By forgotPasswordLink = By.cssSelector("a[href*='forgot'], a[href*='reset'], .forgot-password");

    // ==================== CONSTRUCTOR ====================

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    // ==================== PAGE ACTIONS ====================

    /**
     * Navigate to the login page
     */
    public LoginPage navigateToLoginPage() {
        navigateTo(ConfigReader.getLoginUrl());
        return this;
    }

    /**
     * Enter email/username in the email field
     */
    public LoginPage enterEmail(String email) {
        type(emailField, email);
        return this;
    }

    /**
     * Enter password in the password field
     */
    public LoginPage enterPassword(String password) {
        type(passwordField, password);
        return this;
    }

    /**
     * Click the login button
     */
    public LoginPage clickLoginButton() {
        click(loginButton);
        return this;
    }

    /**
     * Perform complete login with provided credentials
     */
    public void login(String email, String password) {
        enterEmail(email);
        enterPassword(password);
        clickLoginButton();
    }

    /**
     * Login with valid credentials from config
     */
    public void loginWithValidCredentials() {
        login(ConfigReader.getValidEmail(), ConfigReader.getValidPassword());
    }

    /**
     * Login with invalid credentials from config
     */
    public void loginWithInvalidCredentials() {
        login(ConfigReader.getInvalidEmail(), ConfigReader.getInvalidPassword());
    }

    /**
     * Click Remember Me checkbox
     */
    public LoginPage clickRememberMe() {
        click(rememberMeCheckbox);
        return this;
    }

    /**
     * Click Forgot Password link
     */
    public LoginPage clickForgotPassword() {
        click(forgotPasswordLink);
        return this;
    }

    /**
     * Leave email field blank and submit
     */
    public LoginPage submitWithBlankEmail() {
        clearField(emailField);
        enterPassword(ConfigReader.getValidPassword());
        clickLoginButton();
        return this;
    }

    /**
     * Leave password field blank and submit
     */
    public LoginPage submitWithBlankPassword() {
        enterEmail(ConfigReader.getValidEmail());
        clearField(passwordField);
        clickLoginButton();
        return this;
    }

    /**
     * Submit with both fields blank
     */
    public LoginPage submitWithBlankCredentials() {
        clearField(emailField);
        clearField(passwordField);
        clickLoginButton();
        return this;
    }

    // ==================== VERIFICATION METHODS ====================

    /**
     * Check if error message is displayed
     */
    public boolean isErrorMessageDisplayed() {
        return isElementDisplayed(errorMessage);
    }

    /**
     * Get the error message text
     */
    public String getErrorMessageText() {
        return getText(errorMessage);
    }

    /**
     * Check if login was successful (redirected away from login page)
     */
    public boolean isLoginSuccessful() {
        // After successful login, URL should not contain "login"
        sleep(2000); // Wait for redirect
        return !getCurrentUrl().contains("login");
    }

    /**
     * Check if still on login page
     */
    public boolean isOnLoginPage() {
        return getCurrentUrl().contains("login");
    }

    /**
     * Check if email field is displayed
     */
    public boolean isEmailFieldDisplayed() {
        return isElementDisplayed(emailField);
    }

    /**
     * Check if password field is displayed
     */
    public boolean isPasswordFieldDisplayed() {
        return isElementDisplayed(passwordField);
    }

    /**
     * Check if login button is displayed
     */
    public boolean isLoginButtonDisplayed() {
        return isElementDisplayed(loginButton);
    }
}
