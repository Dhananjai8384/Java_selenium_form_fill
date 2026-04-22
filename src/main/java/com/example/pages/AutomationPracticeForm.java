package com.example.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.Keys;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

public class AutomationPracticeForm {
    private WebDriver driver;
    private WebDriverWait wait;

    // Locators for the form elements
    private By firstNameInput = By.id("firstName");
    private By lastNameInput = By.id("lastName");
    private By emailInput = By.id("userEmail");
    private By genderMale = By.xpath("//label[@for='gender-radio-1']");
    private By genderFemale = By.xpath("//label[@for='gender-radio-2']");
    private By genderOther = By.xpath("//label[@for='gender-radio-3']");
    private By mobileInput = By.id("userNumber");
    private By dateOfBirthInput = By.id("dateOfBirthInput");
    private By subjectsInput = By.id("subjectsInput");
    private By hobbiesSports = By.xpath("//label[@for='hobbies-checkbox-1']");
    private By hobbiesReading = By.xpath("//label[@for='hobbies-checkbox-2']");
    private By hobbiesMusic = By.xpath("//label[@for='hobbies-checkbox-3']");
    private By pictureUpload = By.id("uploadPicture");
    private By addressInput = By.id("currentAddress");
    private By stateSelect = By.id("state");
    private By citySelect = By.id("city");
    private By submitButton = By.id("submit");
    private By successModal = By.className("modal-content");
    private By successMessage = By.id("example-modal-sizes-title-lg");

    public AutomationPracticeForm(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void enterFirstName(String firstName) {
        driver.findElement(firstNameInput).sendKeys(firstName);
    }

    public void enterLastName(String lastName) {
        driver.findElement(lastNameInput).sendKeys(lastName);
    }

    public void enterEmail(String email) {
        driver.findElement(emailInput).sendKeys(email);
    }

    public void selectGender(String gender) {
        if (gender.equalsIgnoreCase("male")) {
            driver.findElement(genderMale).click();
        } else if (gender.equalsIgnoreCase("female")) {
            driver.findElement(genderFemale).click();
        } else if (gender.equalsIgnoreCase("other")) {
            driver.findElement(genderOther).click();
        }
    }

    public void enterMobile(String mobile) {
        driver.findElement(mobileInput).sendKeys(mobile);
    }

    public void enterDateOfBirth(String dob) {
        driver.findElement(dateOfBirthInput).clear();
        driver.findElement(dateOfBirthInput).sendKeys(dob);
        // Close the date picker by pressing Escape
        driver.findElement(dateOfBirthInput).sendKeys(Keys.ESCAPE);
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public void enterSubjects(String subjects) {
        driver.findElement(subjectsInput).sendKeys(subjects);
        // Close the subjects dropdown
        driver.findElement(subjectsInput).sendKeys(Keys.ESCAPE);
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public void selectHobbies(String hobbies) {
        try {
            // Scroll down to hobbies section
            ((JavascriptExecutor) driver).executeScript("window.scrollBy(0, 300);");
            Thread.sleep(500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        String[] hobbyList = hobbies.toLowerCase().split(" ");

        for (String hobby : hobbyList) {
            hobby = hobby.trim();
            By hobbyLocator = null;
            
            switch (hobby) {
                case "sports":
                    hobbyLocator = By.xpath("//label[text()='Sports']");
                    break;
                case "reading":
                    hobbyLocator = By.xpath("//label[text()='Reading']");
                    break;
                case "music":
                    hobbyLocator = By.xpath("//label[text()='Music']");
                    break;
                default:
                    System.out.println("Invalid hobby: " + hobby);
                    continue;
            }
            
            if (hobbyLocator != null) {
                try {
                    WebElement label = driver.findElement(hobbyLocator);
                    // Use JavaScript click if regular click doesn't work
                    try {
                        label.click();
                    } catch (Exception e) {
                        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", label);
                    }
                    Thread.sleep(300);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        }
    }

    public void uploadPicture(String filePath) {
        driver.findElement(pictureUpload).sendKeys(filePath);
    }

    public void enterAddress(String address) {
        driver.findElement(addressInput).sendKeys(address);
    }

    public void selectState(String state) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Click dropdown
        WebElement stateDropdown = wait.until(
                ExpectedConditions.elementToBeClickable(By.id("state"))
        );
        stateDropdown.click();

        // Type state
        WebElement input = driver.findElement(By.id("react-select-3-input"));
        input.sendKeys(state);
        input.sendKeys(Keys.ENTER);
    }
    public void selectCity(String city) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Click dropdown
        WebElement cityDropdown = wait.until(
                ExpectedConditions.elementToBeClickable(By.id("city"))
        );
        cityDropdown.click();

        // Type city
        WebElement input = driver.findElement(By.id("react-select-4-input"));
        input.sendKeys(city);
        input.sendKeys(Keys.ENTER);
    }
    public void submitForm() {
        driver.findElement(submitButton).click();
    }

    /**
     * Check if form submission was successful by verifying the success modal appears
     */
    public boolean isFormSubmittedSuccessfully() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(successModal));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Get the success message from the modal
     */
    public String getSuccessMessage() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(successMessage));
            return driver.findElement(successMessage).getText();
        } catch (Exception e) {
            return "Success modal not found";
        }
    }

    /**
     * Get all submitted form data displayed in the response table
     */
    public String getSubmittedFormData() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("table")));
            WebElement table = driver.findElement(By.className("table"));
            return table.getText();
        } catch (Exception e) {
            return "Form data table not found";
        }
    }

    /**
     * Close the success modal
     */
    public void closeSuccessModal() {
        try {
            By closeButton = By.className("close");
            driver.findElement(closeButton).click();
        } catch (Exception e) {
            System.out.println("Close button not found");
        }
    }

    public void fillForm(String firstName, String lastName, String email, String gender, String mobile, String dob, String subjects, String hobbies, String address, String state, String city) {
        enterFirstName(firstName);
        System.out.println();
        enterLastName(lastName);
        enterEmail(email);
        selectGender(gender);
        enterMobile(mobile);
        enterDateOfBirth(dob);
        enterSubjects(subjects);
        selectHobbies(hobbies);
        enterAddress(address);
        selectState(state);
        selectCity(city);
    }
}
