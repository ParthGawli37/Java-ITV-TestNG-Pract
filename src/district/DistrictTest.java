package district;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;
import org.testng.annotations.*;
import org.testng.asserts.SoftAssert;

public class DistrictTest {
	private static WebDriver driver;
	public static SoftAssert soft;
	
	
	
	
	
	
	@BeforeMethod()
	public static void setup() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.district.in/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		soft = new SoftAssert();
	}
	
	@Test()
	public static void selectLocation() {
		//1.title of the page should be - District by Zomato: Movies, Event, DIning, Sport & Concerts Nearby.
		//2.click on the select location and validate select location texxt.is displayed
		//3.Enter Munbai and select Mumbai Validate if Mumbai is selected
		String actTitle = driver.getTitle();
		String expTitle = "12344District by Zomato: Movies, Event, Dining, Sport & Concerts Nearby";
		
		Assert.assertEquals(actTitle, expTitle, "Title is displayed correctly");
		
		WebElement imgLoc = driver.findElement(By.cssSelector("svg[width='32']"));
		imgLoc.click();
		
		boolean selectLocVisible = driver.findElement(By.xpath("//h5[text()='Select Location']")).isDisplayed();
		soft.assertTrue(selectLocVisible,"Select Location is not displayed");
		soft.assertAll();
		
	}

	@AfterMethod()
	public static void teardown() {
		driver.quit();
	}
	
}
