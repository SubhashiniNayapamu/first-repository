package Selenium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;

import com.google.common.util.concurrent.FluentFuture;

public class FluentWait {

	public FluentWait(WebDriver driver) {
		// TODO Auto-generated constructor stub
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demowebshop.tricentis.com/login");
		 WebElement search = driver.findElement(By.id("small-searchterms"));
		 //fluent wait
		 FluentWait wait = new FluentWait(driver);
		 wait.pollingEvery(Duration.ofSeconds(1));
		 wait.withTimeout(Duration.ofSeconds(15));
		 driver.findElement(By.id("small-searchterms")).sendKeys("computer");
		 driver.findElement(By.xpath("(//input[@type='submit'])[1]")).click();
		 WebElement searchpage = driver.findElement(By.xpath("//h1[text()='Search']"));
		 wait.pollingEvery(Duration.ofSeconds(1));
		 wait.withTimeout(Duration.ofSeconds(15));
		 wait.until(ExpectedConditions.visibilityOf(searchpage));
		 driver.quit();

	}

	private void until(ExpectedCondition<WebElement> visibilityOf) {
		// TODO Auto-generated method stub
		
	}

	private void withTimeout(Duration ofSeconds) {
		// TODO Auto-generated method stub
		
	}

	private void pollingEvery(Duration ofSeconds) {
		// TODO Auto-generated method stub
		
	}

}
