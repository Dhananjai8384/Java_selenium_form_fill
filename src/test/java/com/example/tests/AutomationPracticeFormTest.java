package com.example.tests;

import com.example.pages.AutomationPracticeForm;
import com.example.utils.BaseTest;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.time.Duration;

public class AutomationPracticeFormTest extends BaseTest {

    @Test
    public void testAutomationPracticeForm() {

        // Initialize wait
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        // Navigate to the form page
        driver.get("https://demoqa.com/automation-practice-form");

        // Wait for page to load (critical fix)
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                org.openqa.selenium.By.xpath("//*[text()='Student Registration Form']")
        ));

        // Create page object
        AutomationPracticeForm form = new AutomationPracticeForm(driver);

        try {
            // Fill the form with sample data
            System.out.println("Filling form...");
            form.fillForm(
                    "John",
                    "Doe",
                    "john.doe@example.com",
                    "male",
                    "1234567890",
                    "15 May 1990",
                    "Maths",
                    "sports reading",
                    "123 Main St, City, State",
                    "NCR",
                    "Delhi"
            );
            System.out.println("Form filled successfully");
        } catch (Exception e) {
            System.out.println("Error while filling form: " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("Form filling failed", e);
        }

        // Submit the form
        System.out.println("Submitting form...");
        form.submitForm();

        // Wait for success modal (increased timeout)
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    org.openqa.selenium.By.className("modal-body")
            ));
            System.out.println("Success modal appeared");
        } catch (Exception e) {
            System.out.println("Success modal did not appear: " + e.getMessage());
            throw new RuntimeException("Form submission failed - modal not visible", e);
        }

        // Verify submission
        boolean isSubmitted = form.isFormSubmittedSuccessfully();

        SoftAssert softAssert = new SoftAssert();
        softAssert.assertTrue(isSubmitted, "Form submission failed - Success modal not displayed");

        // Get success message
        String successMessage = form.getSuccessMessage();
        System.out.println("\n========================================");
        System.out.println("✓ FORM SUBMISSION SUCCESSFUL");
        System.out.println("========================================");
        System.out.println("Success Message: " + successMessage);
        System.out.println("========================================\n");

        // Get submitted data
        String formData = form.getSubmittedFormData();
        System.out.println("========================================");
        System.out.println("SUBMITTED FORM DATA");
        System.out.println("========================================");
        System.out.println(formData);
        System.out.println("========================================\n");

        // Assertions
        softAssert.assertTrue(formData.contains("John"), "First name not found in response");
        softAssert.assertTrue(formData.contains("Doe"), "Last name not found in response");
        softAssert.assertTrue(formData.contains("john.doe@example.com"), "Email not found in response");
        softAssert.assertTrue(formData.contains("1234567890"), "Mobile number not found in response");

        softAssert.assertAll();
    }
}