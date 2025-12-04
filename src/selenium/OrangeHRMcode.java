package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class OrangeHRMcode {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
     
		// Launching the browser 
		WebDriver driver =  new ChromeDriver();
		
		// Passing the URL 
		driver.get("https://opensource-demo.orangehrmlive.com/");
		
		// Maximize the broswer
		driver.manage().window().maximize();
		Thread.sleep(2000);

		// Getting the URL in console 
		System.out.println(driver.getCurrentUrl());
		Thread.sleep(1000);

		// Passing the username and password 
		driver.findElement(By.name("username")).sendKeys("Admin");        // UserName
		Thread.sleep(1000);
		driver.findElement(By.name("password")).sendKeys("admin123");     // password
		Thread.sleep(1000); 
		
		// Click on login button 
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		Thread.sleep(2000);

		// Performing action on the Time section 
		driver.findElement(By.xpath("//a[@href='/web/index.php/time/viewTimeModule']")).click();
		Thread.sleep(5000);
				
		//click action for attendence dropdown 
		driver.findElement(By.xpath("//span[@class='oxd-topbar-body-nav-tab-item' and normalize-space()='Attendance']")).click();
		Thread.sleep(2000);

		// selection of dropdown 
		driver.findElement(By.linkText("My Records")).click();
		Thread.sleep(5000);
		
		// selection of project info section
		driver.findElement(By.xpath("//span[@class='oxd-topbar-body-nav-tab-item' and normalize-space()='Project Info']")).click();
		Thread.sleep(2000);

		// selection of dropdown 
		driver.findElement(By.linkText("Projects")).click();
		Thread.sleep(2000);

		// Closing the browser 
		driver.close();
		
	}

}
