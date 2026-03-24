package Assignment;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleMultipleWindows {

	
	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		String parent = driver.getWindowHandle();
		driver.findElement(By.xpath("//section[text()='Popups']")).click();
		
		driver.findElement(By.xpath("//section[text()='Browser Windows']")).click();
		
		driver.findElement(By.linkText("Multiple Windows")).click();
		
		driver.findElement(By.xpath("//button[text()='Shop Now']")).click();
		
		//driver.findElement(By.xpath("//button[text()='Add to Cart']")).click();
		 Set<String> child = driver.getWindowHandles();
		 child.remove(parent);
		 
		 for(String child1:child) {
			 driver.switchTo().window(child1);
			 driver.findElement(By.xpath("//button[text()='Add to Cart']")).click();
			 driver.switchTo().window(parent);
		 }
		
		

	}

}
