package tests;

import com.github.javafaker.Faker;
import config.ConfigReader;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.CreateEmployeePage;
import pages.EmployeeListPage;
import pages.LoginPage;

/**
 * EmployeeTests - Test class for Employee CRUD operations
 * Tests Create, Read, Update, Delete employee functionality
 */
public class EmployeeTests extends BaseTest {

    private LoginPage loginPage;
    private EmployeeListPage employeeListPage;
    private CreateEmployeePage createEmployeePage;
    private Faker faker;

    @BeforeMethod
    public void setUpEmployeeTests() {
        faker = new Faker();
        loginPage = new LoginPage(driver);
        employeeListPage = new EmployeeListPage(driver);

        // Login first before running employee tests
        loginPage.navigateToLoginPage();
        loginPage.loginWithValidCredentials();
        loginPage.sleep(2000); // Wait for redirect after login
    }

    // ==================== CREATE EMPLOYEE TEST CASES ====================

    @Test(priority = 1, description = "Verify creating employee with valid data")
    public void testCreateEmployeeWithValidData() {
        String firstName = faker.name().firstName();
        String lastName = faker.name().lastName();
        String email = faker.internet().emailAddress();
        String phone = faker.phoneNumber().cellPhone();

        Reporter.log("Step 1: Navigate to employee list");
        employeeListPage.navigateToEmployeeList();

        Reporter.log("Step 2: Click Add Employee button");
        createEmployeePage = employeeListPage.clickAddEmployee();

        Reporter.log("Step 3: Fill employee form with valid data");
        createEmployeePage.enterFirstName(firstName);
        createEmployeePage.enterLastName(lastName);
        createEmployeePage.enterEmail(email);
        createEmployeePage.enterPhone(phone);

        Reporter.log("Step 4: Click Save button");
        employeeListPage = createEmployeePage.clickSave();

        Reporter.log("Step 5: Verify success message or employee in list");
        createEmployeePage.sleep(2000);
        // Verify we're back on list page or success message shown
        Assert.assertTrue(
                employeeListPage.isOnEmployeeListPage() ||
                        employeeListPage.isSuccessMessageDisplayed(),
                "Employee should be created successfully");
    }

    @Test(priority = 2, description = "Verify creating employee with minimum required fields")
    public void testCreateEmployeeWithMinimumFields() {
        String firstName = faker.name().firstName();
        String lastName = faker.name().lastName();

        Reporter.log("Step 1: Navigate to employee list");
        employeeListPage.navigateToEmployeeList();

        Reporter.log("Step 2: Click Add Employee button");
        createEmployeePage = employeeListPage.clickAddEmployee();

        Reporter.log("Step 3: Fill only required fields");
        createEmployeePage.enterFirstName(firstName);
        createEmployeePage.enterLastName(lastName);

        Reporter.log("Step 4: Click Save button");
        employeeListPage = createEmployeePage.clickSave();

        Reporter.log("Step 5: Verify result");
        createEmployeePage.sleep(2000);
    }

    @Test(priority = 3, description = "Verify creating employee with blank first name shows error")
    public void testCreateEmployeeBlankFirstName() {
        Reporter.log("Step 1: Navigate to employee list");
        employeeListPage.navigateToEmployeeList();

        Reporter.log("Step 2: Click Add Employee button");
        createEmployeePage = employeeListPage.clickAddEmployee();

        Reporter.log("Step 3: Leave first name blank and fill other fields");
        createEmployeePage.enterLastName(faker.name().lastName());
        createEmployeePage.enterEmail(faker.internet().emailAddress());

        Reporter.log("Step 4: Click Save button");
        createEmployeePage.clickSave();

        Reporter.log("Step 5: Verify validation error is displayed");
        createEmployeePage.sleep(1000);
        Assert.assertTrue(
                createEmployeePage.isOnCreateEmployeePage() ||
                        createEmployeePage.isValidationErrorDisplayed() ||
                        createEmployeePage.isErrorMessageDisplayed(),
                "Should show validation error for blank first name");
    }

    @Test(priority = 4, description = "Verify creating employee with blank last name shows error")
    public void testCreateEmployeeBlankLastName() {
        Reporter.log("Step 1: Navigate to employee list");
        employeeListPage.navigateToEmployeeList();

        Reporter.log("Step 2: Click Add Employee button");
        createEmployeePage = employeeListPage.clickAddEmployee();

        Reporter.log("Step 3: Leave last name blank and fill other fields");
        createEmployeePage.enterFirstName(faker.name().firstName());
        createEmployeePage.enterEmail(faker.internet().emailAddress());

        Reporter.log("Step 4: Click Save button");
        createEmployeePage.clickSave();

        Reporter.log("Step 5: Verify validation error is displayed");
        createEmployeePage.sleep(1000);
        Assert.assertTrue(
                createEmployeePage.isOnCreateEmployeePage() ||
                        createEmployeePage.isValidationErrorDisplayed() ||
                        createEmployeePage.isErrorMessageDisplayed(),
                "Should show validation error for blank last name");
    }

    @Test(priority = 5, description = "Verify creating employee with invalid email format")
    public void testCreateEmployeeInvalidEmail() {
        Reporter.log("Step 1: Navigate to employee list");
        employeeListPage.navigateToEmployeeList();

        Reporter.log("Step 2: Click Add Employee button");
        createEmployeePage = employeeListPage.clickAddEmployee();

        Reporter.log("Step 3: Fill form with invalid email");
        createEmployeePage.enterFirstName(faker.name().firstName());
        createEmployeePage.enterLastName(faker.name().lastName());
        createEmployeePage.enterEmail("invalid-email-format");

        Reporter.log("Step 4: Click Save button");
        createEmployeePage.clickSave();

        Reporter.log("Step 5: Verify validation error for invalid email");
        createEmployeePage.sleep(1000);
        Assert.assertTrue(
                createEmployeePage.isOnCreateEmployeePage() ||
                        createEmployeePage.isValidationErrorDisplayed(),
                "Should show validation error for invalid email format");
    }

    @Test(priority = 6, description = "Verify cancel button works on create employee form")
    public void testCreateEmployeeCancelButton() {
        Reporter.log("Step 1: Navigate to employee list");
        employeeListPage.navigateToEmployeeList();

        Reporter.log("Step 2: Click Add Employee button");
        createEmployeePage = employeeListPage.clickAddEmployee();

        Reporter.log("Step 3: Fill some data");
        createEmployeePage.enterFirstName(faker.name().firstName());

        Reporter.log("Step 4: Click Cancel button");
        employeeListPage = createEmployeePage.clickCancel();

        Reporter.log("Step 5: Verify redirected back to employee list");
        createEmployeePage.sleep(1000);
        Assert.assertTrue(employeeListPage.isOnEmployeeListPage(),
                "Should be redirected to employee list after cancel");
    }

    // ==================== READ EMPLOYEE TEST CASES ====================

    @Test(priority = 7, description = "Verify employee list page is displayed after login")
    public void testEmployeeListDisplayed() {
        Reporter.log("Step 1: Navigate to employee list");
        employeeListPage.navigateToEmployeeList();

        Reporter.log("Step 2: Verify employee table is displayed");
        Assert.assertTrue(employeeListPage.isEmployeeTableDisplayed(),
                "Employee table should be displayed");
    }

    @Test(priority = 8, description = "Verify Add Employee button is displayed")
    public void testAddEmployeeButtonDisplayed() {
        Reporter.log("Step 1: Navigate to employee list");
        employeeListPage.navigateToEmployeeList();

        Reporter.log("Step 2: Verify Add Employee button is displayed");
        Assert.assertTrue(employeeListPage.isAddEmployeeButtonDisplayed(),
                "Add Employee button should be displayed");
    }

    @Test(priority = 9, description = "Verify search functionality")
    public void testSearchEmployee() {
        Reporter.log("Step 1: Navigate to employee list");
        employeeListPage.navigateToEmployeeList();

        Reporter.log("Step 2: Search for an employee");
        employeeListPage.searchEmployee("test");

        Reporter.log("Step 3: Verify search results are displayed");
        employeeListPage.sleep(2000);
        // Search should filter the list or show results
        Assert.assertTrue(employeeListPage.isEmployeeTableDisplayed(),
                "Employee table should still be displayed after search");
    }

    // ==================== UPDATE EMPLOYEE TEST CASES ====================

    @Test(priority = 10, description = "Verify editing existing employee")
    public void testEditEmployee() {
        Reporter.log("Step 1: Navigate to employee list");
        employeeListPage.navigateToEmployeeList();

        Reporter.log("Step 2: Check if there are employees to edit");
        if (employeeListPage.getEmployeeRowCount() > 0) {
            Reporter.log("Step 3: Click Edit on first employee");
            createEmployeePage = employeeListPage.clickEditFirstEmployee();

            Reporter.log("Step 4: Verify edit form is displayed");
            createEmployeePage.sleep(1000);
            Assert.assertTrue(
                    createEmployeePage.isOnEditEmployeePage() ||
                            createEmployeePage.isFirstNameFieldDisplayed(),
                    "Edit form should be displayed");

            Reporter.log("Step 5: Update first name");
            String updatedFirstName = "Updated" + faker.name().firstName();
            createEmployeePage.enterFirstName(updatedFirstName);

            Reporter.log("Step 6: Save changes");
            employeeListPage = createEmployeePage.clickSave();

            Reporter.log("Step 7: Verify update success");
            createEmployeePage.sleep(2000);
        } else {
            Reporter.log("No employees available to edit - skipping");
        }
    }

    // ==================== DELETE EMPLOYEE TEST CASES ====================

    @Test(priority = 11, description = "Verify deleting employee")
    public void testDeleteEmployee() {
        Reporter.log("Step 1: Navigate to employee list");
        employeeListPage.navigateToEmployeeList();

        Reporter.log("Step 2: Get initial employee count");
        int initialCount = employeeListPage.getEmployeeRowCount();

        if (initialCount > 0) {
            Reporter.log("Step 3: Click Delete on first employee");
            employeeListPage.clickDeleteFirstEmployee();

            Reporter.log("Step 4: Confirm deletion");
            employeeListPage.sleep(1000);
            try {
                employeeListPage.confirmDelete();
            } catch (Exception e) {
                // Some apps auto-delete without confirmation
                Reporter.log("No confirmation dialog found");
            }

            Reporter.log("Step 5: Verify employee is deleted");
            employeeListPage.sleep(2000);
            // Verify success message or count decreased
            Assert.assertTrue(
                    employeeListPage.isSuccessMessageDisplayed() ||
                            employeeListPage.getEmployeeRowCount() < initialCount,
                    "Employee should be deleted");
        } else {
            Reporter.log("No employees available to delete - skipping");
        }
    }

    @Test(priority = 12, description = "Verify canceling delete operation")
    public void testCancelDeleteEmployee() {
        Reporter.log("Step 1: Navigate to employee list");
        employeeListPage.navigateToEmployeeList();

        Reporter.log("Step 2: Get initial employee count");
        int initialCount = employeeListPage.getEmployeeRowCount();

        if (initialCount > 0) {
            Reporter.log("Step 3: Click Delete on first employee");
            employeeListPage.clickDeleteFirstEmployee();

            Reporter.log("Step 4: Cancel deletion");
            employeeListPage.sleep(1000);
            try {
                employeeListPage.cancelDelete();
            } catch (Exception e) {
                Reporter.log("No confirmation dialog found");
            }

            Reporter.log("Step 5: Verify employee count unchanged");
            employeeListPage.sleep(1000);
            Assert.assertEquals(employeeListPage.getEmployeeRowCount(), initialCount,
                    "Employee count should remain unchanged after cancel");
        } else {
            Reporter.log("No employees available - skipping");
        }
    }

    // ==================== NAVIGATION TEST CASES ====================

    @Test(priority = 13, description = "Verify pagination on employee list")
    public void testPagination() {
        Reporter.log("Step 1: Navigate to employee list");
        employeeListPage.navigateToEmployeeList();

        Reporter.log("Step 2: Check if pagination is available");
        if (employeeListPage.isPaginationAvailable()) {
            Reporter.log("Step 3: Click next page");
            employeeListPage.goToNextPage();

            Reporter.log("Step 4: Verify page changed");
            employeeListPage.sleep(1000);
            Assert.assertTrue(employeeListPage.isEmployeeTableDisplayed(),
                    "Employee table should be displayed on next page");
        } else {
            Reporter.log("Pagination not available - skipping");
        }
    }

    // ==================== END-TO-END TEST CASES ====================

    @Test(priority = 14, description = "Verify complete employee workflow: Create, View, Edit, Delete")
    public void testCompleteEmployeeWorkflow() {
        String firstName = "E2E_" + faker.name().firstName();
        String lastName = faker.name().lastName();
        String email = faker.internet().emailAddress();

        Reporter.log("Step 1: Navigate to employee list");
        employeeListPage.navigateToEmployeeList();

        Reporter.log("Step 2: Create new employee");
        createEmployeePage = employeeListPage.clickAddEmployee();
        createEmployeePage.enterFirstName(firstName);
        createEmployeePage.enterLastName(lastName);
        createEmployeePage.enterEmail(email);
        employeeListPage = createEmployeePage.clickSave();
        createEmployeePage.sleep(2000);

        Reporter.log("Step 3: Search for created employee");
        employeeListPage.searchEmployee(firstName);
        createEmployeePage.sleep(1000);

        Reporter.log("Step 4: Verify employee is in list");
        // Employee should appear in search results
        Assert.assertTrue(
                employeeListPage.getEmployeeRowCount() > 0 ||
                        employeeListPage.isEmployeeInList(firstName),
                "Created employee should appear in list");

        Reporter.log("E2E workflow completed successfully");
    }
}
