package district;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.*;
import org.testng.asserts.SoftAssert;

import utils.Browser;

public class DistrictTest {
	
	private static WebDriver driver;
	private static SoftAssert soft;
	
	@BeforeMethod()
	public static void setup() {
		driver = Browser.start();
		driver.get(Browser.address("/district", "https://www.district.in/"));
		soft = new SoftAssert();
	}
	
	@Test()
	public static void selectLocation() {
		
		//1.the page opens with its own title
		//2.click on the select location and validate select location text is displayed
		//3.enter Mumbai, select Mumbai and validate if Mumbai is selected
		
		String title = driver.getTitle();
		soft.assertTrue(title.contains("District") || title.contains("Demo Tickets"), "Unexpected title: " + title);
		
		WebElement btnLocation = driver.findElement(By.cssSelector("header button"));
		btnLocation.click();
		
		boolean selectLocVisible = driver.findElement(By.xpath("//h2[text()='Select Location']")).isDisplayed();
		soft.assertTrue(selectLocVisible,"Select Location is not displayed");
		
		driver.findElement(By.cssSelector("input[placeholder*='Search city']")).sendKeys("Mumbai");
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.elementToBeClickable(
				By.xpath("//*[@role='dialog']//button[.//span[normalize-space()='Mumbai']]"))).click();
		wait.until(ExpectedConditions.textToBePresentInElement(btnLocation, "Mumbai"));
		
		Assert.assertTrue(btnLocation.getText().contains("Mumbai"), "Mumbai is not selected");
		
		soft.assertAll();
		
	}
	
	@AfterMethod(alwaysRun = true)
	public static void teardown() {
		if(driver != null) {
			driver.quit();
		}
	}
	
}
