package com.demoqa.tests.elements;

import com.demoqa.tests.BaseTest;
import com.demoqa.pages.elements.UploadDownloadPage;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.File;

public class UploadDownloadTest extends BaseTest {

    @Test
    public void testFileUpload() {
        UploadDownloadPage uploadDownloadPage = new UploadDownloadPage(driver, wait);

        // Create test file
        String filePath = System.getProperty("user.dir") + File.separator + "test-file.txt";
        try {
            new java.io.FileWriter(filePath).close();
        } catch (Exception e) {
            e.printStackTrace();
        }

        uploadDownloadPage.open();
        uploadDownloadPage.uploadFile(filePath);

        String uploadedPath = uploadDownloadPage.getUploadedFilePath();
        Assert.assertTrue(uploadedPath.contains("test-file.txt"),
                "Uploaded file path should contain file name");

        // Cleanup
        new File(filePath).delete();
    }
}