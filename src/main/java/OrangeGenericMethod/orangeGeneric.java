package OrangeGenericMethod;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import BaseClass.baseOrange;

public class orangeGeneric extends baseOrange{

	public static void dropdown(WebElement ele, String text) {
		Select s = new Select(ele);
		s.selectByVisibleText(text);
	}
}
