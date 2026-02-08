package locatorsDemo;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class PartialLinkTextDemo {

	WebDriver driver;
@BeforeTest
	public void setup () {
		
	driver = new ChromeDriver();
	driver.manage().window().maximize();
	}
@Test
	public void linkTest() throws InterruptedException {
		driver.navigate().to("https://hollandandbarrett.com/");
		Thread.sleep(5000);
		driver.findElement(By.xpath("//*[@id=\"onetrust-accept-btn-handler\"]")).click();
		driver.findElement(By.partialLinkText("Vitamins")).click();
		List<WebElement> links = driver.findElements(By.xpath("//a"));
		int nolinks = links.size();
		System.out.println("No. of links in Holland and Barrett Application: " + nolinks);
		for (int i = 0; i < links.size(); i++) {
			System.out.println(links.get(i).getText());
			
			String str = links.get(i).getText();
			String str1 = "Vitamins";
			if (str == str1) {
				driver.findElement(By.linkText("Vitamins")).click();
			}
		}
	}
@AfterTest
	public void teardown() {
		driver.quit();
	}
}
