package com.crm.POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Claim {
	 @FindBy(xpath = "//span[text()='Claim']")
	    private WebElement claimModule;

	    @FindBy(xpath = "//button[text()=' Submit Claim ']")
	    private WebElement submitClaimBtn;

	    public Claim(WebDriver driver) {
	        PageFactory.initElements(driver, this);
	    }

	    public void openClaimModule() {
	        claimModule.click();
	    }

	    public void submitClaim() {
	        submitClaimBtn.click();
	    }

}
