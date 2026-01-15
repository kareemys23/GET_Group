package pages;

import base.BasePage;
import com.github.javafaker.Faker;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * CreateEmployeePage - Page Object for Create/Edit Employee functionality
 * Contains locators and methods for employee form operations
 *
 * TODO: Update locators based on actual application elements
 */
public class CreateEmployeePage extends BasePage {

    private final Faker faker = new Faker();

    // ==================== LOCATORS ====================
    // TODO: Update these locators based on your application's actual HTML elements

    // Form fields
    private final By firstNameField = By.cssSelector("input[name*='first'], input[name*='fname'], #firstName, #first_name");
    private final By lastNameField = By.cssSelector("input[name*='last'], input[name*='lname'], #lastName, #last_name");
    private final By emailField = By.cssSelector("input[type='email'], input[name*='email'], #email");
    private final By phoneField = By.cssSelector("input[type='tel'], input[name*='phone'], input[name*='mobile'], #phone");
    private final By addressField = By.cssSelector("input[name*='address'], textarea[name*='address'], #address");
    private final By departmentField = By.cssSelector("select[name*='department'], #department, input[name*='department']");
    private final By positionField = By.cssSelector("select[name*='position'], #position, input[name*='position'], input[name*='title']");
    private final By salaryField = By.cssSelector("input[name*='salary'], #salary");
    private final By hireDateField = By.cssSelector("input[type='date'], input[name*='hire'], input[name*='date'], #hireDate");
    private final By statusField = By.cssSelector("select[name*='status'], #status");

    // Buttons
    private final By saveButton = By.cssSelector("button[type='submit'], input[type='submit'], .btn-save, #save-btn, .btn-primary");
    private final By cancelButton = By.cssSelector("a[href*='list'], button.cancel, .btn-cancel, #cancel-btn, .btn-secondary");
    private final By resetButton = By.cssSelector("button[type='reset'], .btn-reset, #reset-btn");

    // Messages
    private final By successMessage = By.cssSelector(".alert-success, .success-message, .toast-success");
    private final By errorMessage = By.cssSelector(".alert-danger, .error-message, .invalid-feedback, .error");
    private final By validationError = By.cssSelector(".validation-error, .field-error, .invalid-feedback");

    // Form title/header
    private final By pageTitle = By.cssSelector("h1, h2, .page-title, .form-title");

    // ==================== CONSTRUCTOR ====================

    public CreateEmployeePage(WebDriver driver) {
        super(driver);
    }

    // ==================== PAGE ACTIONS ====================

    /**
     * Enter first name
     */
    public CreateEmployeePage enterFirstName(String firstName) {
        type(firstNameField, firstName);
        return this;
    }

    /**
     * Enter last name
     */
    public CreateEmployeePage enterLastName(String lastName) {
        type(lastNameField, lastName);
        return this;
    }

    /**
     * Enter email
     */
    public CreateEmployeePage enterEmail(String email) {
        type(emailField, email);
        return this;
    }

    /**
     * Enter phone number
     */
    public CreateEmployeePage enterPhone(String phone) {
        type(phoneField, phone);
        return this;
    }

    /**
     * Enter address
     */
    public CreateEmployeePage enterAddress(String address) {
        type(addressField, address);
        return this;
    }

    /**
     * Select department from dropdown
     */
    public CreateEmployeePage selectDepartment(String department) {
        try {
            selectByVisibleText(departmentField, department);
        } catch (Exception e) {
            // If it's not a dropdown, try typing
            type(departmentField, department);
        }
        return this;
    }

    /**
     * Select position from dropdown
     */
    public CreateEmployeePage selectPosition(String position) {
        try {
            selectByVisibleText(positionField, position);
        } catch (Exception e) {
            // If it's not a dropdown, try typing
            type(positionField, position);
        }
        return this;
    }

    /**
     * Enter salary
     */
    public CreateEmployeePage enterSalary(String salary) {
        type(salaryField, salary);
        return this;
    }

    /**
     * Enter hire date
     */
    public CreateEmployeePage enterHireDate(String date) {
        type(hireDateField, date);
        return this;
    }

    /**
     * Select status
     */
    public CreateEmployeePage selectStatus(String status) {
        try {
            selectByVisibleText(statusField, status);
        } catch (Exception e) {
            type(statusField, status);
        }
        return this;
    }

    /**
     * Click Save button
     */
    public EmployeeListPage clickSave() {
        click(saveButton);
        return new EmployeeListPage(driver);
    }

    /**
     * Click Cancel button
     */
    public EmployeeListPage clickCancel() {
        click(cancelButton);
        return new EmployeeListPage(driver);
    }

    /**
     * Click Reset button
     */
    public CreateEmployeePage clickReset() {
        click(resetButton);
        return this;
    }

    /**
     * Fill all required fields with provided data
     */
    public CreateEmployeePage fillEmployeeForm(String firstName, String lastName, String email,
                                                String phone, String department, String position) {
        enterFirstName(firstName);
        enterLastName(lastName);
        enterEmail(email);
        enterPhone(phone);
        selectDepartment(department);
        selectPosition(position);
        return this;
    }

    /**
     * Fill form with random data using Faker
     */
    public CreateEmployeePage fillEmployeeFormWithRandomData() {
        String randomEmail = faker.internet().emailAddress();
        String randomPhone = faker.phoneNumber().cellPhone();

        enterFirstName(faker.name().firstName());
        enterLastName(faker.name().lastName());
        enterEmail(randomEmail);
        enterPhone(randomPhone);
        return this;
    }

    /**
     * Create employee with valid data and save
     */
    public EmployeeListPage createEmployeeWithValidData(String firstName, String lastName,
                                                         String email, String phone) {
        enterFirstName(firstName);
        enterLastName(lastName);
        enterEmail(email);
        enterPhone(phone);
        return clickSave();
    }

    /**
     * Submit form with blank first name
     */
    public CreateEmployeePage submitWithBlankFirstName() {
        clearField(firstNameField);
        enterLastName(faker.name().lastName());
        enterEmail(faker.internet().emailAddress());
        click(saveButton);
        return this;
    }

    /**
     * Submit form with blank last name
     */
    public CreateEmployeePage submitWithBlankLastName() {
        enterFirstName(faker.name().firstName());
        clearField(lastNameField);
        enterEmail(faker.internet().emailAddress());
        click(saveButton);
        return this;
    }

    /**
     * Submit form with invalid email format
     */
    public CreateEmployeePage submitWithInvalidEmail() {
        enterFirstName(faker.name().firstName());
        enterLastName(faker.name().lastName());
        enterEmail("invalid-email-format");
        click(saveButton);
        return this;
    }

    /**
     * Submit form with all fields blank
     */
    public CreateEmployeePage submitWithAllFieldsBlank() {
        clearField(firstNameField);
        clearField(lastNameField);
        clearField(emailField);
        click(saveButton);
        return this;
    }

    // ==================== VERIFICATION METHODS ====================

    /**
     * Check if success message is displayed
     */
    public boolean isSuccessMessageDisplayed() {
        sleep(1000);
        return isElementDisplayed(successMessage);
    }

    /**
     * Get success message text
     */
    public String getSuccessMessageText() {
        return getText(successMessage);
    }

    /**
     * Check if error message is displayed
     */
    public boolean isErrorMessageDisplayed() {
        return isElementDisplayed(errorMessage);
    }

    /**
     * Get error message text
     */
    public String getErrorMessageText() {
        return getText(errorMessage);
    }

    /**
     * Check if validation error is displayed
     */
    public boolean isValidationErrorDisplayed() {
        return isElementDisplayed(validationError);
    }

    /**
     * Check if on create employee page
     */
    public boolean isOnCreateEmployeePage() {
        return getCurrentUrl().contains("create") || getCurrentUrl().contains("add");
    }

    /**
     * Check if on edit employee page
     */
    public boolean isOnEditEmployeePage() {
        return getCurrentUrl().contains("edit");
    }

    /**
     * Check if first name field is displayed
     */
    public boolean isFirstNameFieldDisplayed() {
        return isElementDisplayed(firstNameField);
    }

    /**
     * Check if last name field is displayed
     */
    public boolean isLastNameFieldDisplayed() {
        return isElementDisplayed(lastNameField);
    }

    /**
     * Check if email field is displayed
     */
    public boolean isEmailFieldDisplayed() {
        return isElementDisplayed(emailField);
    }

    /**
     * Check if save button is displayed
     */
    public boolean isSaveButtonDisplayed() {
        return isElementDisplayed(saveButton);
    }

    /**
     * Get page title
     */
    public String getPageTitleText() {
        return getText(pageTitle);
    }

    /**
     * Get value from first name field
     */
    public String getFirstNameValue() {
        return getAttribute(firstNameField, "value");
    }

    /**
     * Get value from last name field
     */
    public String getLastNameValue() {
        return getAttribute(lastNameField, "value");
    }

    /**
     * Get value from email field
     */
    public String getEmailValue() {
        return getAttribute(emailField, "value");
    }
}
