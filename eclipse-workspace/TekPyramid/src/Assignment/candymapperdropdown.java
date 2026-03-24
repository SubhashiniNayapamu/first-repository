package Assignment;

import java.time.Duration;

import org.dataloader.annotations.VisibleForTesting;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class candymapperdropdown {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
    
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://candymapper.com/");
		JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollTo(0, 500);");

		try {
		driver.findElement(By.id("popup-widget307423-close-icon")).click();
		}catch(Exception e) {
		}
		WebElement drop = driver.findElement(By.id("iframe-undefined13"));
		driver.switchTo().frame(drop);
		WebElement dropdown = driver.findElement(By.id("tCounty"));
		Select s =new Select(dropdown);
		s.selectByVisibleText("Devon");
		

	}

}
//(//*[@class='header-secondary-links-icon'])[3]==clinque app
//(//div[@class='_31z7R_']//a)[2] === flipkart
