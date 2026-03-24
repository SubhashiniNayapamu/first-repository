package Selenium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ShadowDocElement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demoapps.qspiders.com/ui/shadow?sublist=0");
		driver.findElement(By.xpath("//selection[contains[text(),'shadow root element'")).click();
		driver.findElement(By.xpath("//selection[contains[text(),'shadow root element')])[2]")).click();
		SearchContext shadow_host = driver.findElement(By.xpath("//form/div[1]")).getShadowRoot();
		driver.findElement(By.cssSelector("//input[type='text")).sendKeys("subhashini");
		SearchContext shadow_host1 = driver.findElement(By.xpath("//form/div[2]")).getShadowRoot();
		driver.findElement(By.cssSelector("//input[type='text")).sendKeys("subha");
	}

}
