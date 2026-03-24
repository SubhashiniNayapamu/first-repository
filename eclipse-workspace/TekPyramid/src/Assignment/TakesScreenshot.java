package Assignment;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class TakesScreenshot {

	public static void main(String[] args) throws IOException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/login");
		
		 driver.findElement(By.partialLinkText("Electronics")).click();
		 driver.findElement(By.partialLinkText("Cell phones")).click();
		 driver.findElement(By.xpath("(//input[@value='Add to cart'])[1]")).click();
		 driver.findElement(By.xpath("(//input[@value='Add to cart'])[2]")).click();
		 driver.findElement(By.partialLinkText("Jewelry")).click();

		 //driver.findElement(By.linkText("Create Your Own Jewelry")).click();
		 //driver.findElement(By.id("Create Your Own Jewelry")).click();
		 //driver.findElement(By.xpath("//input[@type='button']/../..//input[@id='add-to-cart-button-71']")).click();
		 //driver.findElement(By.xpath("(//input[@id='add-to-cart-button-71'])[1]")).click();
		 driver.findElement(By.linkText("Black & White Diamond Heart")).click();
		 driver.findElement(By.xpath("//input[@id='add-to-cart-button-14']")).click();
		 
		// driver.findElement(By.partialLinkText("Gift Cards")).click();
		 //driver.findElement(By.linkText("$5 Virtual Gift Card")).click();
		 //driver.findElement(By.xpath("//input[@id='add-to-cart-button-1']")).click();
		 driver.findElement(By.linkText("Shopping cart")).click();
		 
		 org.openqa.selenium.TakesScreenshot ts=(org.openqa.selenium.TakesScreenshot)driver;
			File temp = ts.getScreenshotAs(OutputType.FILE);
			File src= new File("./Screenshot/demoscreen.png") ;
			FileHandler.copy(temp, src);
		
		 

	}
}
