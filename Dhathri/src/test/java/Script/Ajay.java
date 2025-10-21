package Script;

import java.awt.AWTException;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import utilities.BaseClass;
import utilities.ThreadUsage;
import utilities.listerImplimentation;

public class Ajay extends BaseClass {
	@Test(dataProvider = "fetchData")
	public void money(String data) throws InterruptedException, AWTException, IOException {
		ThreadUsage.getDriver()
				.get("https://cybersmart.wnscaresfoundation.org/Students/index?Country=India&ChannelPartner=dhf");
		ThreadUsage.getDriver().findElement(By.xpath("//button[text()='Next']")).click();
		ThreadUsage.getDriver().findElement(By.xpath("//input[@name='Name']")).sendKeys(data);
		WebElement drop = ThreadUsage.getDriver().findElement(By.xpath("//select[@id='SelectedClassName']"));
		Select s = new Select(drop);
		s.selectByIndex(1);
		WebElement state = ThreadUsage.getDriver().findElement(By.xpath("//select[@id='SelectedLocationName']"));
		Select s1 = new Select(state);
		s1.selectByValue("Karnataka");
		WebElement ele = ThreadUsage.getDriver().findElement(By.xpath("//button[@id='onetrust-accept-btn-handler']"));
		if (ele.isDisplayed()) {
			ele.click();
			System.out.println("clicked 1");
		} else {
			WebDriverWait wait = new WebDriverWait(ThreadUsage.getDriver(), Duration.ofSeconds(120));
			wait.until(ExpectedConditions.visibilityOf(ele));
			ele.click();
			System.out.println("clicked 2");
		}
		ThreadUsage.getDriver().findElement(By.xpath("//button[text()='Next']")).click();
		ThreadUsage.getDriver().findElement(By.xpath("//img[@class='img img-fluid']")).click();
		for (int k = 0; k <= 4; k++) {
			ThreadUsage.getDriver().findElement(By.xpath("//button[text()='Next']")).click();
			Thread.sleep(1000);
			ThreadUsage.getDriver().findElement(By.xpath("//video[@class='video shadow']")).click();
			JavascriptExecutor js = (JavascriptExecutor) ThreadUsage.getDriver();
			js.executeScript("document.getElementsByTagName('video')[0].playbackRate = 2;");
			if (k > 0) {
				ThreadUsage.getDriver().navigate().back();
				for (int i = 0; i <= 4; i++) {
					for (int j = 1; j <= 4; j++) {
						ThreadUsage.getDriver().findElement(By
								.xpath("//ul[@class='question-answer ml-auto question-answer2 optiona']/li[" + j + "]"))
								.click();
						if ((ThreadUsage.getDriver().findElement(By.xpath("//button[text()='Next']"))).isDisplayed()) {
							ThreadUsage.getDriver().findElement(By.xpath("//button[text()='Next']")).click();
							break;
						}
					}
				}
			} else {
				WebElement quiz = ThreadUsage.getDriver().findElement(By.xpath("//button[text()='Take Quiz']"));
				if (quiz.isDisplayed()) {
					quiz.click();
				} else {
					WebDriverWait wait = new WebDriverWait(ThreadUsage.getDriver(), Duration.ofSeconds(120));
					wait.until(ExpectedConditions.visibilityOf(quiz));
					quiz.click();
					System.out.println("waited");
				}
				for (int i = 0; i <= 4; i++) {
					for (int j = 1; j <= 4; j++) {
						ThreadUsage.getDriver().findElement(By
								.xpath("//ul[@class='question-answer ml-auto question-answer2 optiona']/li[" + j + "]"))
								.click();
						if ((ThreadUsage.getDriver().findElement(By.xpath("//button[text()='Next']"))).isDisplayed()) {
							ThreadUsage.getDriver().findElement(By.xpath("//button[text()='Next']")).click();
							break;
						}
					}
				}
			}
		}
		ThreadUsage.getDriver().findElement(By.xpath("//button[text()='Next']")).click();
		Thread.sleep(1000);
		ThreadUsage.getDriver().findElement(By.xpath("//button[@type='submit']")).click();
		// System.out.println(data + " execution completed");

	}

	@DataProvider(name = "fetchData")
	public Object[][] testData() throws EncryptedDocumentException, IOException {
		FileInputStream fis = new FileInputStream("C:\\Users\\Administrator\\Documents\\Names\\Book2.xlsx");
		Workbook eb = WorkbookFactory.create(fis);
		Sheet sh = eb.getSheet("Sheet1");
		int rowCount = sh.getLastRowNum();
		Object[][] data = new Object[rowCount - 1][1];
		for (int m = 1; m < rowCount; m++) {
			Row r = sh.getRow(m);
			Cell ce = r.getCell(1);
			data[m - 1][0] = (ce != null) ? ce.toString() : "";
		}
		eb.close();
		return data;
	}

}
