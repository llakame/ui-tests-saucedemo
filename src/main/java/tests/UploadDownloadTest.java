package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.UploadDownloadPage;

public class UploadDownloadTest extends BaseTest {

    @Test
    public void testFileUpload() throws Exception {
        UploadDownloadPage uploadPage = new UploadDownloadPage(driver, wait);
        uploadPage.open();

        String filePath = uploadPage.createTestFile();
        uploadPage.uploadFile(filePath);

        String uploadedText = uploadPage.getUploadedFileName();
        Assert.assertTrue(uploadedText.contains("testfile.txt"),
                "Ожидалось отображение имени загруженного файла");
    }
}