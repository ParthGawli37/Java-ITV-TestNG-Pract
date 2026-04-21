package orange;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;

public class Login {
	public static WebDriver driver;
	
	
	@BeforeClass
	public static void beforeClass() {
		System.out.println("Before class");
		driver = new ChromeDriver();
		
	}
	
	@BeforeMethod
	public static void beforeMethod() {
		System.out.println("Before method");
		driver.manage().window().maximize();
		
		//
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	}
	
	
	@Test(priority = 1, groups = {"smoke",  "regression"})
	public static void login() {
		System.out.println("Excuting Login test case");
	}
	
	@Test(priority = 3, groups = "sanity")
	public static void SearchMovie() {
		System.out.println("2Excuting Search in for movie test case");
	}
	
	@Test(priority = 2, groups = "regression")
	public static void SetLocation() {
		System.out.println("3Excuting set Location");
	}
	
	@Test(priority = 4, groups = "sanity", dependsOnMethods="login")
	public static void logout() {
		System.out.println("Excuting Logout test case");
	}
	
//	@AfterMethod
//	public static void afterMethod() {
//		System.out.println("after method");
//		
//	}
//	
	@AfterClass
	public static void afterClass() {
		System.out.println("after class");
		driver.close();
	}
	
   
}
