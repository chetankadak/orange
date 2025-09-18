package OrangePages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import BaseClass.baseOrange;

public class orangelogout extends baseOrange{

	public static By tab = By.xpath("//span[@class='oxd-userdropdown-tab']");
	public static By logout = By.xpath("//a[normalize-space()='Logout']");
	
   public static void clickLogout(By tab,By logout) {
	   WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

       
       WebElement clicktab = wait.until(ExpectedConditions.visibilityOfElementLocated(tab));
       ((JavascriptExecutor) driver).executeScript("arguments[0].click();", clicktab);
       
       WebElement logoutpage = wait.until(ExpectedConditions.elementToBeClickable(logout));
       logoutpage.click();
}
}
