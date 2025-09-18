package StepDefinationFile;

import org.openqa.selenium.By;

import OrangePages.orangelogout;
import io.cucumber.java.en.When;

public class logoutStepDefination extends orangelogout{

	@When("user click on logout")
	public static void user_click_on_logout() {
		clickLogout(tab,logout);
	}
}
