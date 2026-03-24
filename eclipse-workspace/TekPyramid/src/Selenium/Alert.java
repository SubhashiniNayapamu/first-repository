package Selenium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Alert {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demowebshop.tricentis.com/login");
		driver.findElement(By.xpath("(//input[@type='submit'])[1]")).click();
	        org.openqa.selenium.Alert alert = driver.switchTo().alert();
	        alert.accept();
	        Thread.sleep(2000);
	        driver.findElement(By.id("small-searchterms")).sendKeys("build path");

	}

}
