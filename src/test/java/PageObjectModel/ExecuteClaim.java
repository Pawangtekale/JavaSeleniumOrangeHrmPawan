package PageObjectModel;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import com.crm.POM.Leave;
import com.crm.POM.Login;

public class ExecuteClaim {
	 @Test
	    public void leaveTest() {
	        WebDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	        
	        Login login=new Login(driver);
			login.username().sendKeys("Admin");
			login.password().sendKeys("admin123");
			login.loginButton().click();
			
	        Leave leave = new Leave(driver);
	        leave.openLeaveModule();
	        leave.clickApplyLeave();

	        driver.quit();
	    }

}
