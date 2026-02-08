/*write a program using selenium web driver using web elements methods and count number of links present in holland 
and barrett home page and click 4th link in the page.*/
//compare the clicked link with existing link and display the link which is clicked.


package locatorsDemo;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TagNameDemo {

	public static void main(String[] args) throws InterruptedException {
		
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.navigate().to("https://hollandandbarrett.com/");
		Thread.sleep(5000);
		driver.findElement(By.xpath("//*[@id=\"onetrust-accept-btn-handler\"]")).click();
		
		List<WebElement> allLinks = driver.findElements(By.tagName("a"));
		System.out.println(allLinks.size());
		
		for (WebElement ele : allLinks) {
			System.out.println(ele.isDisplayed());
			System.out.println(ele.isEnabled());
			System.out.println(ele.getAttribute("href"));
			System.out.println(ele.isSelected());
			System.out.println(ele.getTagName());
		}
		
		// click 4th link
		WebElement ele = allLinks.get(3);
		ele.click();
		
		

	}

}
