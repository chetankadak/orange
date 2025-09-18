package OrangePages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import BaseClass.baseOrange;


public class orangeContactDetails extends baseOrange{

	static WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
	//label[normalize-space()='Street 1']//parent::div//following-sibling::div//input
	public static By myinfo = By.xpath("//span[normalize-space()='My Info']");
	public static By contactdetails = By.xpath("//a[normalize-space()='Contact Details']");
	public static By street1 = By.xpath("//label[text()='Street 1']//parent::div//parent::div//div[2]/input");
	public static By street2 = By.xpath("//label[normalize-space()='Street 2']//parent::div//following-sibling::div//input");
	public static By city = By.xpath("//label[normalize-space()='City']//parent::div//following-sibling::div//input");
	public static By state = By.xpath("//label[normalize-space()='State/Province']//parent::div//following-sibling::div//input");
	public static By postalcode = By.xpath("//label[normalize-space()='Zip/Postal Code']//parent::div//following-sibling::div//input");
	public static By country = By.xpath("//div[text()='-- Select --']");
	public static By Home = By.xpath("//div//label[text()='Home']//parent::div//following-sibling::div//input");
	public static By Mobile = By.xpath("//label[text()='Mobile']//parent::div//following-sibling::div//input");
	public static By workemail = By.xpath("//label[text()='Work Email']//parent::div//following-sibling::div//input");
	public static By otheremail = By.xpath("//label[text()='Other Email']//parent::div//following-sibling::div//input");
	public static By save = By.xpath("//button[text()=' Save ']");
	
	public static void clickMyInfo() {
		WebElement ele =wait.until(ExpectedConditions.visibilityOfElementLocated(myinfo));
		ele.click();
		//driver.findElement(myinfo).click();
	}
	
	public static void clickContactDetails() {
		WebElement ele =wait.until(ExpectedConditions.visibilityOfElementLocated(contactdetails));
		ele.click();
		//driver.findElement(contactdetails).click();
	}
	
	public static void inputStreet1(String text) {
		WebElement web =driver.findElement(street1);
		web.clear();
		web.sendKeys(text);
	}
	
	public static void inputStreet2(String text) {
		System.out.println("street2 entered");
		driver.findElement(street2).sendKeys(text);
		
	}
	
	public static void inputCity(String text) {
		driver.findElement(city).sendKeys(text);
	}
	
	public static void inputState(String text) {
		driver.findElement(state).sendKeys(text);
	}
	
	public static void inputPostalCode(String text) {
		driver.findElement(postalcode).sendKeys(text);
		
	}
	
	public static void inputCountry(String text) {
		List<WebElement> web = driver.findElements(country);
		for(int i=0; i<=web.size()-1;i++) {
			if(web.get(i).getText().equals(text)) {
				web.get(i).click();
			}
		}
	}
	
	public static void inputHome(String text) {
		driver.findElement(Home).sendKeys(text);
	}
	
	public static void inputMobile(String text) {
		driver.findElement(Mobile).sendKeys(text);
	}
	
	public static void inputworkemail(String text) {
		driver.findElement(workemail).sendKeys(text);
	}
	
	public static void inputotheremail(String text) {
		driver.findElement(otheremail).sendKeys(text);
	}
	
	public static void savebutton() {
		driver.findElement(save).click();
	}
}



