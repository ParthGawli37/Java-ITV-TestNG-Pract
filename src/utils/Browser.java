package utils;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Browser {

	/** Opens Chrome. Add -Dheadless=true to run without showing it. */
	public static WebDriver start() {
		ChromeOptions options = new ChromeOptions();
		boolean headless = Boolean.getBoolean("headless");
		if(headless) {
			options.addArguments("--headless=new", "--window-size=1920,1080");
		}
		WebDriver driver = new ChromeDriver(options);
		if(!headless) {
			driver.manage().window().maximize();
		}
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		return driver;
	}

	/** The practice page bundled with this project, or the live address with -Dsite=live. */
	public static String address(String demoPage, String liveUrl) {
		return "live".equals(System.getProperty("site")) ? liveUrl : DemoSite.url() + demoPage;
	}

}
