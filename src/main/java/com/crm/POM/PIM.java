package com.crm.POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PIM {
	 @FindBy(xpath = "//button[text()=' Add ']")
	    private WebElement addEmployeeBtn;

	    public PIM(WebDriver driver) {
	        PageFactory.initElements(driver, this);
	    }

	    public void clickAddEmployee() {
	        addEmployeeBtn.click();
	    }
	

}
