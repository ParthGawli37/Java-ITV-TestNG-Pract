package orange;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.*;

import utils.Browser;

public class AppLogin {
	
	private static WebDriver driver;
	@BeforeMethod()
	public static void setup() {
		driver = Browser.start();
		driver.get(Browser.address("/auth/login",
				"https://opensource-demo.orangehrmlive.com/web/index.php/auth/login"));
		
	}

	@Parameters({"username","password"})
	@Test(invocationCount=2)
	public static void login(String uid, String pwd) {
		WebElement edtUsername = driver.findElement(By.name("username"));
		WebElement edtPassword = driver.findElement(By.name("password"));
		WebElement btnLogin = driver.findElement(By.cssSelector("[type='submit']"));
		edtUsername.sendKeys(uid);
		edtPassword.sendKeys(pwd);
		btnLogin.click();
		
		new WebDriverWait(driver, Duration.ofSeconds(20)).until(ExpectedConditions.urlContains("/dashboard/"));
		Assert.assertTrue(driver.findElement(By.xpath("//h6[text()='Dashboard']")).isDisplayed());
	}
	
	@AfterMethod(alwaysRun = true)
	public static void tearDown() {
		if(driver != null) {
			driver.quit();
		}
	}
}
