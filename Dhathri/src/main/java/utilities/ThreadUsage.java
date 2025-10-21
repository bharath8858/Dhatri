package utilities;

import org.openqa.selenium.chrome.ChromeDriver;

public class ThreadUsage {
	public static ThreadLocal<ChromeDriver>driver = new ThreadLocal<ChromeDriver>();

	public static ChromeDriver getDriver() {
		return driver.get();
	}

	public static void setDriver(ChromeDriver actdriver) {
		driver.set(actdriver);
	}

}
