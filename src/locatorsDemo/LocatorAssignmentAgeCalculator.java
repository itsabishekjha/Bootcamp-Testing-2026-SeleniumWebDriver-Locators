package locatorsDemo;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class LocatorAssignmentAgeCalculator {
	WebDriver driver;
	@BeforeTest
		public void setup () {
			
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		}
	@Test
		public void linkTest() throws InterruptedException {
		
		int Total = 0;
			driver.navigate().to("https://www.easycalculation.com/");
			Thread.sleep(5000);
			driver.findElement(By.xpath("//a[@href='//www.easycalculation.com/date-day/age-calculator.php']")).click();
			List<WebElement> links = driver.findElements(By.xpath("//a"));
			int linkCount = links.size();
			Total = Total + links.size();
			System.out.println("Number of links: " + linkCount);
			for (int i = 10; i < 21; i++) {
				System.out.println(links.get(i).getText());
			}
			List<WebElement> allImg = driver.findElements(By.tagName("img"));
			System.out.println("No. of Images: " + allImg.size());
			for (int j = 0; j < 5; j++) {
				System.out.println(allImg.get(j).getAttribute("src"));
				System.out.println(allImg.get(j).getTagName());
			}
			driver.findElement(By.id("i21")).sendKeys("5");
			driver.findElement(By.id("i22")).sendKeys("12");
			driver.findElement(By.id("i23")).sendKeys("2003");
			driver.findElement(By.xpath("//input[@name='but']")).click();
			Thread.sleep(10000);
			
			
			WebElement yourAge = driver.findElement(By.id("r1"));
			String ageText = yourAge.getAttribute("value");
			System.out.println("Your age is: " + ageText);
			
			WebElement yourAgeinDays = driver.findElement(By.id("r4"));
			String ageinDaysText = yourAgeinDays.getAttribute("value");
			System.out.println("Your age is in Days: " + ageinDaysText);
			
			WebElement yourAgeinHours = driver.findElement(By.id("r3"));
			String ageinHoursText = yourAgeinHours.getAttribute("value");
			System.out.println("Your age is in Hours: " + ageinHoursText);
			
			WebElement yourAgeinMinutes = driver.findElement(By.id("r2"));
			String ageinMinutesText = yourAgeinMinutes.getAttribute("value");
			System.out.println("Your age is in Minutes: " + ageinMinutesText);
			
		}
	@AfterTest
		public void teardown() throws InterruptedException {
		driver.findElement(By.xpath("//input[@value='Reset']")).click();
		Thread.sleep(5000);
			driver.quit();
		}
}
