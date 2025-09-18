package OrangePages;
import java.time.Duration;

////ul[@class='oxd-dropdown-menu']//li//a[normalize-space()='Change Password']
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import BaseClass.baseOrange;

public class orangechangepassword extends baseOrange{
//
	public static By changepassword = By.xpath("//span[@class='oxd-userdropdown-tab']");
	public static By profileDropdown = By.xpath("//a[normalize-space()='Change Password']");
	public static By password = By.xpath("//label[text()='Password']//parent::div//following-sibling::div//input");
	public static By currentpassword = By.xpath("//label[text()='Current Password']//parent::div//following-sibling::div//input");
	public static By confirmpassword = By.xpath("//label[text()='Confirm Password']//parent::div//following-sibling::div//input");
	public static By savebutton = By.xpath("//button[@type='submit']");
	
	public static void clickChangePassword(By changepassword, By profileDropdown) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

       
        WebElement changePwd = wait.until(ExpectedConditions.visibilityOfElementLocated(changepassword));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", changePwd);
        
        WebElement profile = wait.until(ExpectedConditions.elementToBeClickable(profileDropdown));
        profile.click();
    }
	
	public static void inputPassword(String text) {
		driver.findElement(password).sendKeys(text);
	}
	
	public static void inputcurrentpassword(String text) {
		driver.findElement(currentpassword).sendKeys(text);
	}
    
	public static void inputconfirmpassword(String text) {
		driver.findElement(confirmpassword).sendKeys(text);
	}
	
	public static void clickSaveButton() {
		driver.findElement(savebutton).click();
	}
}
