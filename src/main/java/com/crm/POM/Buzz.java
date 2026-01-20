package com.crm.POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Buzz {
	 @FindBy(xpath = "//span[text()='Buzz']")
	    private WebElement buzzModule;

	    @FindBy(xpath = "//textarea[@placeholder=\"What's on your mind?\"]")
	    private WebElement buzzTextArea;

	    @FindBy(xpath = "//button[text()=' Post ']")
	    private WebElement postButton;

	    public Buzz(WebDriver driver) {
	        PageFactory.initElements(driver, this);
	    }

	    public void openBuzzModule() {
	        buzzModule.click();
	    }

	    public void postMessage(String message) {
	        buzzTextArea.sendKeys(message);
	        postButton.click();
	    }

}
