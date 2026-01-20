package com.crm.POM;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Leave {
	 @FindBy(xpath = "//span[text()='Leave']")
	    private WebElement leaveModule;

	    @FindBy(xpath = "//a[text()='Apply']")
	    private WebElement applyLeave;

	    public Leave(WebDriver driver) {
	        PageFactory.initElements(driver, this);
	    }

	    public void openLeaveModule() {
	        leaveModule.click();
	    }

	    public void clickApplyLeave() {
	        applyLeave.click();
	    }

}
