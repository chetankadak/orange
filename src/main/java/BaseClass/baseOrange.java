package BaseClass;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class baseOrange {

	public static String browser="chrome";
	public static String URL="https://opensource-demo.orangehrmlive.com/web/index.php/auth/login";                   
	public static WebDriver driver;

	public static void browserInitzation(String browser,String URL)
	{
		switch(browser)
		{
		case "chrome":
			 WebDriverManager.chromedriver().setup();
			 driver= new ChromeDriver();
			 driver.get(URL);
			 break;
			 
		case "IE":
			 WebDriverManager.iedriver().setup();
			 driver= new InternetExplorerDriver();
			 break;	
		
		}
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
		
	
	public static void browser_Close()
	{
		driver.close();
	}
}
