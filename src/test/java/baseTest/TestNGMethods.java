package baseTest;

import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class TestNGMethods {
	
	
	WebDriver driver;
	
	
	@BeforeTest
	public void setup() {
		
		driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		driver.get("https://www.saucedemo.com/");
		
	}
	
	
	
	@Test	(priority= 0)
	public void Login() {
		
		System.out.println(driver.getCurrentUrl());
		
		driver.findElement(By.id("user-name")).sendKeys("standard_user");
		
		driver.findElement(By.id("password")).sendKeys("secret_sauce");
		
		driver.findElement(By.id("login-button")).click();
		
//		Assert.assertEquals(driver.getTitle(),"Swag Labs");	
		
//		SoftAssert sa = new SoftAssert();
//		
//		sa.assertEquals(driver.getTitle(),"Swag Labsss");
//		
//		sa.assertAll();
	}

	
	
	@Test(priority= 1)
	public void login1() {
		
		AssertJUnit.assertEquals(driver.getTitle(),"Swag Labs");		
	}
	
	
	
	@Test (priority= 2)
	public void AddtoCart() {
		
		driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();	
	}
	
	
	@AfterTest 
	public void teardown() {
		
		driver.quit();
	}
	
}
