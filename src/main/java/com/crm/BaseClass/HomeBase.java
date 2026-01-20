package com.crm.BaseClass;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

import com.crm.FilrUtility.ReadFromProperty;
import com.crm.POM.HomePage;
import com.crm.POM.Login;

public class HomeBase {
	public static WebDriver driver;
	
	@BeforeClass
	public void preCondition() throws IOException
	{
		
		String browser = ReadFromProperty.readProperty("browser");
		String url = ReadFromProperty.readProperty("url");
		if(browser.equalsIgnoreCase("chrome")) 
		{
			driver=new ChromeDriver();
		}
		else if(browser.equalsIgnoreCase("firefox"))
		{
			driver=new FirefoxDriver();
		}
		else if(browser.equalsIgnoreCase("edge"))
		{
			driver=new EdgeDriver();
		}
		else if(browser.equalsIgnoreCase("safari"))
		{
			driver=new SafariDriver();
		}
		else {
			driver=new ChromeDriver();
		}
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get(url);
		
		
	}
	@BeforeMethod
	public void login() throws IOException 
	{
		String username = ReadFromProperty.readProperty("username");
		String password = ReadFromProperty.readProperty("password");
		Login log = new Login(driver);
		log.username().sendKeys(username);
		log.password().sendKeys(password);
		log.loginButton().click();
	}
	@AfterMethod
	public void logout() {
		HomePage home = new HomePage(driver);
		home.profileIcon().click();
		home.logout().click();
		
	}

	@AfterClass
	public void postCondition() {
	driver.quit();	
	}

}
