package Assignment;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseOver {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.clinique.in/");
		WebElement over = driver.findElement(By.partialLinkText("Skincare"));
		Actions a = new Actions(driver);
		a.moveToElement(over).perform();
		
	 List<WebElement> option = driver.findElements(By.xpath("//a[contains(text(),'All Skincare')]/following-sibling::a"));
      for(WebElement ele:option) {
    	  System.out.println(ele);
      }
	}

}
