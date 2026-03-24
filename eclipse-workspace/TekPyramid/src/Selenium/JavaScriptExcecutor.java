package Selenium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class JavaScriptExcecutor {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demowebshop.tricentis.com/login");
		driver.findElement(By.id("small-searchterms"));
		JavascriptExecutor js =(JavascriptExecutor)driver;
		
		js.executeScript("document.getElementById('small-searchterms').value='moblies';");
		Thread.sleep(2000);
		WebElement search = driver.findElement(By.xpath("//input[@type='submit']"));
		js.executeScript("arguments[0].click();",search);
	
	}

}
