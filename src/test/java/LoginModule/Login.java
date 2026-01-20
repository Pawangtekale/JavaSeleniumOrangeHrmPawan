package LoginModule;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.Keys;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

import com.crm.FilrUtility.ReadFromExcle;
import com.crm.BaseClass.BaseClassForLogin;
import com.crm.BaseClass.HomeBase;
import com.crm.POM.HomePagePOM;

public class Login extends  BaseClassForLogin {
	@Test
	public void TC_Login_001() throws EncryptedDocumentException, IOException   {
		
		@Test(priority = 0)
		public void TC_01() throws Exception {

			String username = ReadFromProperties.readProperties("username");
	        String password = ReadFromProperties.readProperties("password");
	        LoginPom log = new LoginPom(driver);
	        log.username().sendKeys(username);
	        log.password().sendKeys(password);
	        log.loginButton().click();
		    assertTrue(driver.getCurrentUrl().contains("dashboard"),"You are not in home page");
		    Reporter.log("You are successfully entered into Home page",true);
		}


		@Test(priority = 1)
		public void TC_02() {
		    LoginPom login = new LoginPom(driver);
		    assertTrue(login.loginButton().isEnabled());
		    Reporter.log("Login button is enabled",true);

		}

		@Test(priority = 2)
		public void verifyForgotPasswordLink() {
		    LoginPom login = new LoginPom(driver);
		   assertTrue(login.forgot_pass().isDisplayed());
		    Reporter.log("Forgot password link is displayed",true);

		}

		@Test(priority = 3)
		public void clickForgotPasswordLink() {
		    LoginPom login = new LoginPom(driver);
		    login.forgot_pass().click();

		    assertTrue(driver.getCurrentUrl().contains("requestPasswordResetCode"));
		    Reporter.log("You are successfully entered Reset password page",true);

		}
		
		@Test(priority = 4)
		public void verifyUsernameFieldOnResetPage() {
		    LoginPom login = new LoginPom(driver);
		    login.forgot_pass().click();

		    assertTrue(login.reset_btn().isDisplayed());
		}
		
		@Test(priority = 5)
		public void resetPasswordWithValidUsername() throws Exception {
		    LoginPom login = new LoginPom(driver);
		    login.forgot_pass().click();

		    login.forgot_username().sendKeys(ReadFromProperties.readProperties("username"));
		    login.reset_btn().click();

		    assertTrue(login.successMsg().isDisplayed());
		}
		
		@Test(priority = 6)
		public void resetPasswordWithInvalidUsername() {
		    LoginPom login = new LoginPom(driver);
		    login.forgot_pass().click();

		    login.forgot_username().sendKeys("InvalidUser123");
		    login.reset_btn().click();

		   assertTrue(login.resetRequiredMsg().isDisplayed());
		}

		@Test(priority = 7)
		public void resetPasswordWithBlankUsername() {
		    LoginPom login = new LoginPom(driver);
		    login.forgot_pass().click();

		    login.reset_btn().click();
		    assertTrue(login.resetRequiredMsg().isDisplayed());
		}
		
		@Test(priority = 8)
		public void verifyResetButtonEnabled() {
		    LoginPom login = new LoginPom(driver);
		    login.forgot_pass().click();

		    assertTrue(login.reset_btn().isEnabled());
		}

		@Test(priority = 9)
		public void verifyCancelButtonEnabled() {
		    LoginPom login = new LoginPom(driver);
		    login.forgot_pass().click();

		    assertTrue(login.cancel_btn().isEnabled());
		}

		
		@Test(priority = 10)
		public void cancelResetPassword() {
		    LoginPom login = new LoginPom(driver);
		    login.forgot_pass().click();

		    login.cancel_btn().click();
		    assertTrue(driver.getCurrentUrl().contains("login"));
		}

		@Test(priority = 11)
		public void resetPasswordUsingEnterKey() throws Exception {
		    LoginPom login = new LoginPom(driver);
		    login.forgot_pass().click();

		    login.forgot_username().sendKeys(ReadFromProperties.readProperties("username"));

		    assertTrue(login.successMsg().isDisplayed());
		}


		@Test(priority = 12)
		public void verifyResetSuccessMessageText() throws Exception {
		    LoginPom login = new LoginPom(driver);
		    login.forgot_pass().click();

		    login.forgot_username().sendKeys(ReadFromProperties.readProperties("username"));
		    login.reset_btn().click();

		   assertEquals(login.successMsg().getText(),"Reset Password link sent successfully");
		}

		@Test(priority = 13)
		public void verifyMultipleResetAttempts() throws Exception {
		    LoginPom login = new LoginPom(driver);
		    login.forgot_pass().click();

		    for (int i = 0; i < 2; i++) {
		        login.forgot_username().sendKeys(ReadFromProperties.readProperties("username"));
		        login.reset_btn().click();
		        driver.navigate().refresh();
		    }

		    assertTrue(login.reset_btn().isDisplayed());
		}
		
	}

}
