package Assignment;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.decorators.WebDriverDecorator;

public class flipkart {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

		driver.get("https://flipkart.com/");

		WebElement ele = driver.findElement(By.xpath("//span[text()='Fashion']"));

		Actions action=new Actions(driver);

		action.moveToElement(ele).perform();

		// Find the element to highlight
		WebElement element=driver.findElement(By.xpath("//a[contains(text(),\"Men's T-Shirts\")]"));
       // Call the highlight method

        highlightElement(driver, element);

         // Optional: Pause to view the highlight

        try {

            Thread.sleep(2000); // 2 seconds

        } catch (InterruptedException e) {

            e.printStackTrace();

        }

    }



        // Method to highlight element

         public static void highlightElement(WebDriver driver, WebElement element) {

         JavascriptExecutor js = (JavascriptExecutor) driver;

         // Add a red border

         js.executeScript("arguments[0].style.border='3px solid red'", element);

    

      // Close browser

       //  driver.quit();

	}
         
  // (//a[contains(text(),'T-Shirts')]==xpath
   //(//*[@class='header-secondary-links-icon'])[3] or (//*[local-name()='svg'and @class='header-secondary-links-icon'])[3]
         ////*[local-name()='svg' and @class='ufc-cart-icon-svg']--for bag icon   ===clinique app
   //(//div[@class='_31z7R_']//a)[2] === flipkart app

}
