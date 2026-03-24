package Selenium;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingMultipleWindows {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://edu.gcfglobal.org/en/windows10/tips-for-managing-multiple-windows/1/");
       String parentwindow = driver.getWindowHandle();
       System.out.println(parentwindow);
       Set<String> allwindow = driver.getWindowHandles();
       System.out.println(allwindow);
       String title = driver.getTitle();
       System.out.println(title);
       
	}

}
