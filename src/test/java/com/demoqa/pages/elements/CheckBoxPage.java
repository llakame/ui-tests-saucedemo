package com.demoqa.pages.elements;

import com.demoqa.pages.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckBoxPage extends BasePage {
    private By expandAll = By.xpath("//button[@title='Expand all']");
    private By homeCheckbox = By.xpath("//span[text()='Home']/../span[@class='rct-checkbox']");
    private By result = By.id("result");

    public CheckBoxPage(WebDriver driver) {
        super(driver);
    }

    public void open() {
        driver.get("https://demoqa.com/checkbox");
    }

    public void expandAll() {
        click(expandAll);
    }

    public void selectHomeCheckbox() {
        click(homeCheckbox);
    }

    public String getResultText() {
        return getText(result);
    }
}