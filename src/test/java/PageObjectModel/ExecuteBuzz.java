package PageObjectModel;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import com.crm.POM.Buzz;
import com.crm.POM.Login;

public class ExecuteBuzz {
	@Test
    public void buzzTest() {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        Login login=new Login(driver);
		login.username().sendKeys("Admin");
		login.password().sendKeys("admin123");
		login.loginButton().click();     

        Buzz buzz = new Buzz(driver);
        buzz.openBuzzModule();
        buzz.postMessage("It Testing Message");

        driver.quit();
    }

}
