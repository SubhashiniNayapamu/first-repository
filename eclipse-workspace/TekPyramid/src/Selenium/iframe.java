package Selenium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;


public class iframe {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https:www.hyrtutorials.com/p/frames-practice.html");
		driver.findElement(By.id("name")).sendKeys("hi");
		WebElement frame1 = driver.findElement(By.id("frm1"));
		driver.switchTo().frame(frame1);
		WebElement dropdwown = driver.findElement(By.id("course"));
		Select sc=new Select(dropdwown);
		sc.selectByIndex(1);
		driver.switchTo().defaultContent();
		driver.findElement(By.id("name")).clear();
		driver.findElement(By.id("name")).sendKeys("heloo");
		
		
		
	}

}
