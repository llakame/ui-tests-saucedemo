package com.demoqa.tests.forms;

import com.demoqa.tests.BaseTest;
import com.demoqa.pages.forms.PracticeFormPage;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.File;

public class PracticeFormTest extends BaseTest {

    @Test
    public void testPracticeFormSubmission() {
        PracticeFormPage practiceForm = new PracticeFormPage(driver, wait);

        // Create test file for upload
        String filePath = System.getProperty("user.dir") + File.separator + "test-picture.jpg";
        try {
            new java.io.FileWriter(filePath).close();
        } catch (Exception e) {
            e.printStackTrace();
        }

        practiceForm.open();

        practiceForm.fillForm("John", "Doe", "john.doe@example.com", "1234567890",
                "123 Main Street, City, Country", filePath);

        practiceForm.submitForm();

        Assert.assertTrue(practiceForm.isModalDisplayed(),
                "Submission modal should be displayed");
        Assert.assertEquals(practiceForm.getModalTitle(), "Thanks for submitting the form",
                "Modal title should match expected");

        // Cleanup
        new File(filePath).delete();
    }
}