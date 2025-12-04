package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SeleniumCode {

    public static void main(String[] args) throws InterruptedException
    {
        // Launch Chrome Browser
        WebDriver driver = new ChromeDriver();

        // Maximizing the Window of the browser
        driver.manage().window().maximize();

        // Passing URL in the given browser
        driver.get("https://app.dev.c6insights.com");

        // Delaying the launch of the browser
        Thread.sleep(3000); 

        // Passing Email and Password by using findElement() method 
        driver.findElement(By.name("email")).sendKeys("Geotabmain25@gmail.com");
        driver.findElement(By.name("password")).sendKeys("Darby@202");

        // Performing click action after passing email and password for login button 
        driver.findElement(By.xpath("//button[@aria-label='Log In']")).click();

        System.out.println(driver.findElement(By.tagName("label")).getText());
        
        
//       // To fetch the error message in console 
//       System.out.println(driver.findElement(By.cssSelector("Log")).getText());
//       Thread.sleep(3000); 

        //Printing the title of the page for the website which we are passing
        System.out.println(driver.getTitle());

        // Delaying 
        Thread.sleep(4000); 

        // Closing the Browser after launching the application
        driver.close();


    }
}
 