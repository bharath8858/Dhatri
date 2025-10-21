package utilities;

import java.time.Duration;
import java.util.HashMap;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

public class BaseClass {

	@BeforeClass
	public void openingBrowser() {
		System.out.println("before class started");
	}
	@BeforeMethod
	public void beforeMethosd() {
		
		System.out.println("before method started");
		HashMap<String, Object> prefs = new HashMap<String, Object>();
		prefs.put("savefile.default_directory", "C:\\Users\\Administrator\\Documents\\WFH FIles");
		prefs.put("printing.print_preview_sticky_settings.appState",
				"{\"recentDestinations\":[{\"id\":\"Save as PDF\",\"origin\":\"local\",\"account\":\"\"}],\"selectedDestinationId\":\"Save as PDF\",\"version\":2}");
		prefs.put("download.prompt_for_download", false);
		prefs.put("download.directory_upgrade", true);
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--kiosk-printing");
		options.setExperimentalOption("prefs", prefs);
		ChromeDriver driver = new ChromeDriver(options);
		ThreadUsage.setDriver(driver);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));

	}
	@AfterMethod
	public void afterMethod() {
		System.out.println("after method executed");
		ThreadUsage.getDriver().close();
		
	}
	@AfterClass
	public void afterClass() {
		
		System.out.println("after class executed");
	
	}
}
