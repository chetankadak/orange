package OrangePages;

import org.openqa.selenium.By;

import BaseClass.baseOrange;

public class orangeLoginPage extends baseOrange{

	public static By username = By.name("username");
	public static By password = By.name("password");
	public static By login = By.xpath("//button[normalize-space()='Login']");
	
	public static void inputUsername(String text) {
		driver.findElement(username).sendKeys(text);
	}
	
	public static void inputPassword(String text) {
		driver.findElement(password).sendKeys(text);
	}
	
	public static void clickLogin() {
		driver.findElement(login).click();
	}
}
