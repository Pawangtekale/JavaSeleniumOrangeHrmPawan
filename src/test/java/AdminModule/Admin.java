package AdminModule;
import static org.testng.Assert.assertTrue;
import java.io.IOException;
import java.util.List;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.Reporter;
import org.testng.annotations.Test;
import com.crm.FilrUtility.*;
import com.crm.JavaUtility.GenerateDynamicData;
import com.crm.BaseClass.HomeBase;
import com.crm.POM.HomePagePOM;

public class Admin extends HomeBase{

	@Test
	public void TC_0020() throws EncryptedDocumentException, IOException, InterruptedException {
	HomePagePOM home = new HomePagePOM(driver);
	home.admin().click();
	com.crm.POM.Admin admin = new com.crm.POM.Admin(driver);
	admin.addPlus().click();
	Actions act = new Actions(driver);
	act.click(admin.userole()).keyDown(Keys.ARROW_DOWN).keyDown(Keys.ENTER).perform();
	act.click(admin.status()).keyDown(Keys.ARROW_DOWN).keyDown(Keys.ENTER).perform();
	String password = ReadFromExcle.single("Sheet1", 1, 2);
	admin.password().sendKeys(password);
	String empName = ReadFromExcle.single("Sheet1", 1, 3);
	admin.employeeName().sendKeys(empName);
	Thread.sleep(3000);
	act.keyDown(Keys.ARROW_DOWN).keyDown(Keys.ENTER).perform();
	
	String username = GenerateDynamicData.dynamicName(ReadFromExcle.single("Sheet1", 1, 4));
	System.out.println(username);
	admin.username().sendKeys(username);
	admin.confirmPassword().sendKeys(password);
	admin.save().click();
    List<WebElement> adminUser = driver.findElements(By.xpath("//div[text()='"+username+"']"));
    assertTrue(adminUser.size()>0,"Admin is not created");
    Reporter.log("Admin is created suceesfully.........", true);
}
}