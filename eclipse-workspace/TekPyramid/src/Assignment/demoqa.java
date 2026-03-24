package Assignment;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class demoqa {

	public static void main(String[] args) {
	
            WebDriver driver=new FirefoxDriver();
             driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
             driver.get("https://demoqa.com/");
           driver.manage().window().maximize();

           JavascriptExecutor js = (JavascriptExecutor) driver;
          js.executeScript("window.scrollTo(0, 500);");

          driver.findElement(By.xpath("(//div[@class='card mt-4 top-card'])[3]")).click();

            driver.findElement(By.xpath("//span[text()='Browser Windows']")).click();
            String parent = driver.getWindowHandle();
            driver.findElement(By.xpath("//button[text()='New Window Message']")).click();
            Set<String> child = driver.getWindowHandles();
            for(String window:child) {
            	driver.switchTo().window(window);
            	System.out.println(driver.findElement( By.tagName("body")).getText());
	     // WebElement ele = driver.findElement(By.xpath("//body[text()='Knowledge increases by sharing but not by saving. "
	//+ "Please share this website with your friends and in your organization.']"));
	//System.out.println(ele.getText());
            	driver.quit();
            
}



	}
}

/*String parent = driver.getWindowHandle();
((JavascriptExecutor) driver).executeScript("window.scrollTo(0, 500);");
driver.findElement(By.xpath("//button[text()='New Window Message']")).click();

    Set<String> child = driver.getWindowHandles();
  for(String window: child) {
                   
    driver.switchTo().window(window);*/
				


