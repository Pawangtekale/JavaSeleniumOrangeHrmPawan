package com.crm.POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DashBoard {
	 @FindBy(xpath = "//span[text()='PIM']")
	    private WebElement pimModule;

	    @FindBy(xpath = "//span[text()='Admin']")
	    private WebElement adminModule;

	    public DashBoard(WebDriver driver) {
	        PageFactory.initElements(driver, this);
	    }

	    public void clickPIM() {
	        pimModule.click();
	    }

	    public void clickAdmin() {
	        adminModule.click();
	    }
	

}
