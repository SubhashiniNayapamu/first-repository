package Selenium;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class TakesScreenshot {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demowebshop.tricentis.com/login");
		org.openqa.selenium.TakesScreenshot ts=(org.openqa.selenium.TakesScreenshot)driver;
		File temp = ts.getScreenshotAs(OutputType.FILE);
		File src= new File("./Screenshot/demoapp.jeg") ;
		FileHandler.copy(temp, src);
		
	
		

	}

	
	}
