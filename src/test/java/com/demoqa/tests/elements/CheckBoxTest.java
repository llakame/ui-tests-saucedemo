package com.demoqa.tests.elements;

import com.demoqa.pages.elements.CheckBoxPage;
import com.demoqa.tests.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CheckBoxTest extends BaseTest {

    @Test
    public void testCheckBox() {
        CheckBoxPage page = new CheckBoxPage(driver);

        page.open();
        page.expandAll();
        page.selectHomeCheckbox();

        String result = page.getResultText();
        Assert.assertFalse(result.isEmpty(), "Checkbox result should not be empty");
    }
}