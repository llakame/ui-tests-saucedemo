package com.demoqa.tests.widgets;

import com.demoqa.pages.widgets.ProgressBarPage;
import com.demoqa.tests.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ProgressBarTest extends BaseTest {

    @Test
    public void testProgressBarStarts() {
        ProgressBarPage progressBarPage = new ProgressBarPage(driver);

        progressBarPage.open();
        progressBarPage.clickStartStop();

        // Wait for some progress
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        progressBarPage.clickStartStop();

        String progress = progressBarPage.getProgressValue();
        int progressValue = Integer.parseInt(progress);

        Assert.assertTrue(progressValue > 0, "Progress should be greater than 0");
    }

    @Test
    public void testProgressBarReachesTarget() {
        ProgressBarPage progressBarPage = new ProgressBarPage(driver);

        progressBarPage.open();
        progressBarPage.clickStartStop();

        progressBarPage.waitForProgress(50);
        progressBarPage.clickStartStop();

        String progress = progressBarPage.getProgressValue();
        int progressValue = Integer.parseInt(progress);

        Assert.assertTrue(progressValue >= 50, "Progress should be at least 50%");
    }
}