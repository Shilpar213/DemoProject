package selenium;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;



public class AllFieldsCodes {

	public static void main(String[] args) throws InterruptedException
	{
        // ****************** INPUT TYPE CODE ************************
		WebDriver driver = new ChromeDriver();  // Launch Browser
		driver.manage().window().maximize();   // Maximizing window
		driver.get("https://letcode.in/test");
		driver.findElement(By.id("theme-icon")).click();
		Thread.sleep(3000);   //  Delaying 
		
//		driver.findElement(By.xpath("(//a[@class='card-footer-item'])[2]")).click();   // Perform the click action on EDIT 
//		Thread.sleep(2000);   //  Delaying 
//
//		// Passing the details  ( Method 1 ) 
//		driver.findElement(By.id("fullName")).sendKeys("Jyothi Shree");
//		Thread.sleep(1000);   //  Delaying 
//		driver.findElement(By.id("join")).clear();
//		Thread.sleep(1000);   //  Delaying 
//		driver.findElement(By.id("join")).sendKeys("Selenium Java Automation");
//		Thread.sleep(1000);   //  Delaying 
//		driver.findElement(By.id("getMe")).clear();
//		Thread.sleep(1000);   //  Delaying   
//		driver.findElement(By.id("getMe")).sendKeys("There is nothing inside the text box");
//		Thread.sleep(1000);   //  Delaying 
//		driver.findElement(By.id("clearMe")).clear();
//		Thread.sleep(1000); 
//		driver.findElement(By.id("clearMe")).sendKeys("Cleared and Passed the characters");
//		Thread.sleep(1000); 
//		WebElement result = driver.findElement(By.id("noEdit"));
//		System.out.println(result.isEnabled());
//		Thread.sleep(2000); 
		
//        // sendKeys(), getAttribute() , clear() , isEnabled()
//		driver.findElement(By.id("fullName")).sendKeys("Jyothi Shree");
//		Thread.sleep(1000); 
//		WebElement input = driver.findElement(By.id("join"));
//		Thread.sleep(1000); 
//		input.sendKeys("How About you" , Keys.TAB );
//		Thread.sleep(1000); 
//		WebElement name= driver.findElement(By.id("getMe"));
//		String text=name.getAttribute("value");
//		System.out.println(text);
//		Thread.sleep(1000); 
//		driver.findElement(By.id("clearMe")).clear();
//		Thread.sleep(1000);  
//		WebElement result = driver.findElement(By.id("noEdit"));
//		System.out.println(result.isEnabled());
//		Thread.sleep(1000);  
//		WebElement sent = driver.findElement(By.id("dontwrite"));
//		System.out.println(sent.getText());
//		Thread.sleep(1000);
		
//		driver.findElement(By.id("testing")).click();
//		Thread.sleep(3000); 
//	
//		//*************************BUTTONS*****************************
//		driver.findElement(By.xpath("(//a[@class='card-footer-item'])[3]")).click();
//		Thread.sleep(2000); 
//		driver.findElement(By.id("home")).click();
//		Thread.sleep(2000); 
//		driver.findElement(By.id("testing")).click();
//		Thread.sleep(2000); 
//		driver.findElement(By.xpath("(//a[@class='card-footer-item'])[3]")).click();
//		Thread.sleep(2000); 
//	    WebElement button1 = driver.findElement(By.id("color"));
//	    String B1 = button1.getCssValue("color");
//	    System.out.println(B1);
//	    WebElement Button2 = driver.findElement(By.id("property"));
//	    Dimension B2 = Button2.getSize();
//	    System.out.println(B2);
//	    WebElement button3 = driver.findElement(By.id("isDisabled"));
//	    boolean B3 = button3.isEnabled();
//	    System.out.println(B3);
//	    WebElement button4= driver.findElement(By.xpath("//div/h2"));
//	    Actions actions = new Actions(driver);
//	    actions.clickAndHold(button4).perform();
//	    Thread.sleep(3000);
//	    actions.release().perform();
//		Thread.sleep(2000); 
//		driver.findElement(By.id("testing")).click();
//		Thread.sleep(2000); 
//		
//
//		//*************************SELECTION*****************************
//		driver.findElement(By.xpath("(//a[@class='card-footer-item'])[4]")).click();
//		Thread.sleep(2000); 
//		WebElement fruit = driver.findElement(By.id("fruits"));
//        Select fruitSelect = new Select(fruit);
//        fruitSelect.selectByVisibleText("Apple");
//        System.out.println(fruitSelect.getFirstSelectedOption().getText());
//        Thread.sleep(2000);
//
//        WebElement heroes = driver.findElement(By.id("superheros"));
//        Select heroSelect = new Select(heroes);
//        heroSelect.selectByValue("ts");
//        System.out.println(heroSelect.getFirstSelectedOption().getText());
//        Thread.sleep(2000);
//        
//        WebElement languages = driver.findElement(By.id("lang"));
//        Select langSelect = new Select(languages);
//        int lastIndex = langSelect.getOptions().size() - 1;
//        langSelect.selectByIndex(lastIndex);
//        System.out.println((langSelect.getOptions()));
//        Thread.sleep(2000);
//
//        WebElement country1 = driver.findElement(By.id("country"));
//        Select countrySelect = new Select(country1);
//        countrySelect.selectByValue("India");
//        System.out.println(countrySelect.getFirstSelectedOption().getText());
//        Thread.sleep(1000);
//        
//		driver.findElement(By.id("testing")).click();
//        Thread.sleep(2000); 
//		
//		
		// ************************ ALERT ************************************
		driver.findElement(By.xpath("//a[@class='card-footer-item' and normalize-space()='Dialog']")).click();
		Thread.sleep(2000);

		driver.findElement(By.id("accept")).click();
        Alert A1=driver.switchTo().alert();
        System.out.println(A1.getText());
		Thread.sleep(2000);
		A1.dismiss();
		System.out.println("Dismissed");
		Thread.sleep(2000);

		driver.findElement(By.xpath("//button[@id='confirm']")).click();
		Alert A2=driver.switchTo().alert();
		System.out.println(A2.getText());
		Thread.sleep(2000);
		A2.dismiss();
		System.out.println("Dismissed");
		Thread.sleep(2000);

		driver.findElement(By.id("prompt")).click();
		Thread.sleep(2000);
	    Alert A3 = driver.switchTo().alert();
        System.out.println(A3.getText());
        Thread.sleep(2000);
        A3.sendKeys("Shilpa Testing");
        Thread.sleep(2000);
        A3.accept();
        System.out.println("Prompt Alert Accepted After Entering Text");
        Thread.sleep(2000);

        driver.findElement(By.id("modern")).click();
        Thread.sleep(2000);
        driver.findElement(By.xpath("//button[@class='modal-close is-large']")).click();
        Thread.sleep(2000);
    
        driver.findElement(By.id("testing")).click();
		Thread.sleep(5000); 
		
		//*******************FRAME*****************************
//		driver.findElement(By.xpath("//a[@class='card-footer-item'][6]")).click();
//		Thread.sleep(2000);

//		driver.findElement(By.name("fname")).sendKeys("Shilpa");
//		Thread.sleep(2000);
//		driver.findElement(By.name("lname")).sendKeys("Jyothi");
//		Thread.sleep(2000);t

		driver.close();

	}

}
