package PageObjectModel;
import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import com.crm.POM.DashBoard;
import com.crm.POM.Login;

public class ExecuteDashBoard{
	
	@Test
    public void dashboardTest() {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

        //new Login(driver).login("Admin", "admin123");
        Login login=new Login(driver);
		login.username().sendKeys("Admin");
		login.password().sendKeys("admin123");
		login.loginButton().click();

        DashBoard dashboard = new DashBoard(driver);
        dashboard.clickPIM();

        driver.quit();
    }
}

