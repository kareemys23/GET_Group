package pages;

import base.BasePage;
import config.ConfigReader;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

/**
 * EmployeeListPage - Page Object for the Employee List functionality
 * Contains locators and methods for employee list operations
 *
 * TODO: Update locators based on actual application elements
 */
public class EmployeeListPage extends BasePage {

    // ==================== LOCATORS ====================
    // TODO: Update these locators based on your application's actual HTML elements

    // Add/Create Employee button
    private final By addEmployeeButton = By.cssSelector("a[href*='create'], button.add-employee, .btn-add, #add-employee, a.btn-primary");

    // Employee table
    private final By employeeTable = By.cssSelector("table, .employee-table, #employee-table, .data-table");

    // Table rows (employees)
    private final By employeeRows = By.cssSelector("table tbody tr, .employee-row");

    // Search/Filter input
    private final By searchInput = By.cssSelector("input[type='search'], .search-input, #search, input[placeholder*='Search']");

    // Search button
    private final By searchButton = By.cssSelector("button.search-btn, .btn-search, #search-btn");

    // Edit button (first one or generic)
    private final By editButton = By.cssSelector("a[href*='edit'], button.edit-btn, .btn-edit, .fa-edit");

    // Delete button (first one or generic)
    private final By deleteButton = By.cssSelector("a[href*='delete'], button.delete-btn, .btn-delete, .fa-trash");

    // View button (first one or generic)
    private final By viewButton = By.cssSelector("a[href*='view'], button.view-btn, .btn-view, .fa-eye");

    // Pagination elements
    private final By nextPageButton = By.cssSelector(".pagination .next, a[rel='next'], .page-next");
    private final By previousPageButton = By.cssSelector(".pagination .previous, a[rel='prev'], .page-prev");
    private final By pageNumbers = By.cssSelector(".pagination a, .pagination li");

    // Success message
    private final By successMessage = By.cssSelector(".alert-success, .success-message, .toast-success");

    // Confirmation dialog
    private final By confirmDeleteButton = By.cssSelector(".confirm-delete, .btn-confirm, button.btn-danger");
    private final By cancelDeleteButton = By.cssSelector(".cancel-delete, .btn-cancel, button.btn-secondary");

    // Employee count/total
    private final By employeeCount = By.cssSelector(".employee-count, .total-records, .showing-info");

    // ==================== CONSTRUCTOR ====================

    public EmployeeListPage(WebDriver driver) {
        super(driver);
    }

    // ==================== PAGE ACTIONS ====================

    /**
     * Navigate to the employee list page
     */
    public EmployeeListPage navigateToEmployeeList() {
        navigateTo(ConfigReader.getEmployeeListUrl());
        return this;
    }

    /**
     * Click Add/Create Employee button
     */
    public CreateEmployeePage clickAddEmployee() {
        click(addEmployeeButton);
        return new CreateEmployeePage(driver);
    }

    /**
     * Search for an employee
     */
    public EmployeeListPage searchEmployee(String searchText) {
        type(searchInput, searchText);
        if (isElementDisplayed(searchButton)) {
            click(searchButton);
        } else {
            typeWithoutClear(searchInput, "\n"); // Press Enter
        }
        return this;
    }

    /**
     * Clear search input
     */
    public EmployeeListPage clearSearch() {
        clearField(searchInput);
        return this;
    }

    /**
     * Click Edit button for the first employee
     */
    public CreateEmployeePage clickEditFirstEmployee() {
        click(editButton);
        return new CreateEmployeePage(driver);
    }

    /**
     * Click Edit button for a specific row (1-indexed)
     */
    public CreateEmployeePage clickEditEmployee(int rowIndex) {
        List<WebElement> rows = driver.findElements(employeeRows);
        if (rowIndex > 0 && rowIndex <= rows.size()) {
            WebElement row = rows.get(rowIndex - 1);
            WebElement editBtn = row.findElement(By.cssSelector("a[href*='edit'], .edit-btn, .btn-edit, .fa-edit"));
            editBtn.click();
        }
        return new CreateEmployeePage(driver);
    }

    /**
     * Click Delete button for the first employee
     */
    public EmployeeListPage clickDeleteFirstEmployee() {
        click(deleteButton);
        return this;
    }

    /**
     * Click Delete button for a specific row (1-indexed)
     */
    public EmployeeListPage clickDeleteEmployee(int rowIndex) {
        List<WebElement> rows = driver.findElements(employeeRows);
        if (rowIndex > 0 && rowIndex <= rows.size()) {
            WebElement row = rows.get(rowIndex - 1);
            WebElement deleteBtn = row.findElement(By.cssSelector("a[href*='delete'], .delete-btn, .btn-delete, .fa-trash"));
            deleteBtn.click();
        }
        return this;
    }

    /**
     * Confirm deletion in confirmation dialog
     */
    public EmployeeListPage confirmDelete() {
        click(confirmDeleteButton);
        return this;
    }

    /**
     * Cancel deletion in confirmation dialog
     */
    public EmployeeListPage cancelDelete() {
        click(cancelDeleteButton);
        return this;
    }

    /**
     * Click View button for the first employee
     */
    public EmployeeListPage clickViewFirstEmployee() {
        click(viewButton);
        return this;
    }

    /**
     * Go to next page
     */
    public EmployeeListPage goToNextPage() {
        click(nextPageButton);
        return this;
    }

    /**
     * Go to previous page
     */
    public EmployeeListPage goToPreviousPage() {
        click(previousPageButton);
        return this;
    }

    // ==================== VERIFICATION METHODS ====================

    /**
     * Check if employee table is displayed
     */
    public boolean isEmployeeTableDisplayed() {
        return isElementDisplayed(employeeTable);
    }

    /**
     * Get number of employee rows in the current page
     */
    public int getEmployeeRowCount() {
        List<WebElement> rows = driver.findElements(employeeRows);
        return rows.size();
    }

    /**
     * Check if Add Employee button is displayed
     */
    public boolean isAddEmployeeButtonDisplayed() {
        return isElementDisplayed(addEmployeeButton);
    }

    /**
     * Check if success message is displayed
     */
    public boolean isSuccessMessageDisplayed() {
        return isElementDisplayed(successMessage);
    }

    /**
     * Get success message text
     */
    public String getSuccessMessageText() {
        return getText(successMessage);
    }

    /**
     * Check if on employee list page
     */
    public boolean isOnEmployeeListPage() {
        return getCurrentUrl().contains("employee") && getCurrentUrl().contains("list");
    }

    /**
     * Check if employee exists in the table by name
     */
    public boolean isEmployeeInList(String employeeName) {
        List<WebElement> rows = driver.findElements(employeeRows);
        for (WebElement row : rows) {
            if (row.getText().contains(employeeName)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Get employee data from a specific row (1-indexed)
     */
    public String getEmployeeRowText(int rowIndex) {
        List<WebElement> rows = driver.findElements(employeeRows);
        if (rowIndex > 0 && rowIndex <= rows.size()) {
            return rows.get(rowIndex - 1).getText();
        }
        return "";
    }

    /**
     * Check if the list is empty
     */
    public boolean isListEmpty() {
        return getEmployeeRowCount() == 0;
    }

    /**
     * Check if pagination is available
     */
    public boolean isPaginationAvailable() {
        return isElementDisplayed(nextPageButton) || isElementDisplayed(previousPageButton);
    }
}
