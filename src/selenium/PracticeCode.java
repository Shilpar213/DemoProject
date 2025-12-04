package selenium;

import java.nio.ByteBuffer;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class PracticeCode {

	public static void main(String[] args) throws InterruptedException
	{
		// TODO Auto-generated method stub
         
		// Launch browser
		WebDriver driver = new ChromeDriver();
		
		// maximize the browser 
		driver.manage().window().maximize();
		
		// delaying time
		Thread.sleep(8000);
		
		// pass the URL 
		driver.get("https://www.selenium.dev/selenium/web/web-form.html");
		
		// passing value for input box and password and text area
		driver.findElement(By.id("my-text-id")).sendKeys("Jyothi Shree");
		Thread.sleep(2000);

		driver.findElement(By.name("my-password")).sendKeys("Shilpa1234");
		Thread.sleep(2000);

		driver.findElement(By.name("my-textarea")).sendKeys("Selenium WebDriver is a powerful automation tool widely used for web application testing.");
		Thread.sleep(2000);
		
		// Dropdown selection 
		driver.findElement(By.name("my-select")).click();
		Thread.sleep(1500);

//		driver.findElement(By.xpath("//select[@name='my-select']/option[text()='One']")).click();
//	    Thread.sleep(1500);

		Select dropdown = new Select(driver.findElement(By.name("my-select")));
		Thread.sleep(2000);

		dropdown.selectByVisibleText("One");
		Thread.sleep(2000);		
		
		// Click outside to close dropdown
		driver.findElement(By.tagName("body")).click();
		Thread.sleep(2500);		
		
		driver.findElement(By.name("my-datalist")).sendKeys("Java Selenium");
		Thread.sleep(2000);

		driver.findElement(By.id("my-check-1")).click();
		Thread.sleep(1500);

		driver.findElement(By.id("my-check-2")).click();
		Thread.sleep(1500);

		driver.findElement(By.id("my-radio-1")).click();
		Thread.sleep(1500);
		
		driver.findElement(By.id("my-radio-2")).click();
		Thread.sleep(1500);
		
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		Thread.sleep(3000);

		// Hyperlink pass through link text locator 
//		driver.findElement(By.linkText("Return to index")).click();
//		Thread.sleep(2000);

		// delaying time
//		Thread.sleep(5000);
		
		// close the browser
		driver.quit();
	}

}
