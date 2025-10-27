package practice;

import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BookMyShow {
	public static void main(String[] args) throws InterruptedException {

		System.setProperty("Webdriver.chrome.driver",
				"C:\\Users\\welcome\\eclipse-workspace\\Automation\\driver\\chromedriver.exe");
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://in.bookmyshow.com/cinemas/chennai/the-vijay-park-multiplex-injambakkam-ecr-4k-atmos/buytickets/TVHP/20250710");
		driver.manage().window().maximize();
		JavascriptExecutor js = (JavascriptExecutor) driver;
		
		WebElement element = driver.findElement(By.xpath("//span[text()='10:20 PM']"));
		js.executeScript("arguments[0].scrollIntoView(true)", element);
		Thread.sleep(3000);
        element.click();
		//		
//		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//		WebElement element = driver.findElement(By.xpath("//div[text()='From']"));
//		element.sendKeys("Bangalore");
//		Thread.sleep(2000);
//		driver.findElement(By.xpath("//div[text()='Bangalore']")).click();
		
		
		

	}
}
