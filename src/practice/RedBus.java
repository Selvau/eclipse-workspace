package practice;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class RedBus {
	public static void main(String[] args) throws InterruptedException {

		System.setProperty("Webdriver.chrome.driver",
				"C:\\Users\\welcome\\eclipse-workspace\\Automation\\driver\\chromedriver.exe");

		WebDriver driver = new ChromeDriver();
		driver.get("https://www.redbus.in/");
		driver.manage().window().maximize();
		
		Actions a = new Actions(driver);

		WebElement element = driver.findElement(By.xpath("//div[text()='From']"));
		element.click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//div[text()='Bangalore']")).click();

		Thread.sleep(2000);
		driver.findElement(By.xpath("//div[text()='Madurai']")).click();

		Thread.sleep(2000);
		driver.findElement(By.xpath("//i[@class='icon___1e68c6 icon icon-date_range']")).click();

		Thread.sleep(3000);
		WebElement element2 = driver.findElement(By.xpath("//div[@class='dojWrapper___cfd382']//span[@class='doj___21b4b7']"));
		
		a.moveToElement(element2).build().perform();
		a.click().perform();
		
	}

}
