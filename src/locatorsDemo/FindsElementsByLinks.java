/*Count Number of links present in Vitamins & Supplements and print them in sequence order. And also count number
of links present in that page.*/


package locatorsDemo;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class FindsElementsByLinks {
	int Total = 0;
	@Test
	public void findElementById() throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.navigate().to("https://hollandandbarrett.com/");
		Thread.sleep(5000);
		driver.findElement(By.xpath("//*[@id=\"onetrust-accept-btn-handler\"]")).click();
		driver.findElement(By.linkText("Vitamins & Supplements")).click();
		
		List<WebElement> links = driver.findElements(By.xpath("//a"));
		int linkCount = links.size();
		Total = Total + links.size();
		System.out.println("Number of links: " + linkCount);
		
		for(int i = 1; i < links.size(); i++) {
			System.out.println(links.get(i).getText());
		}
		driver.quit();
	}
}
