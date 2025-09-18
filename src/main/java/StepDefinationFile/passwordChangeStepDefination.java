package StepDefinationFile;



import org.openqa.selenium.By;

import OrangePages.orangechangepassword;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class passwordChangeStepDefination extends orangechangepassword{

	@When("user click on change password")
	public static void user_click_on_change_password() {
		clickChangePassword(changepassword,profileDropdown);
	}
	
	@When("user enter new password {string}")
	public static void user_enter_new_password(String text) {
		inputPassword(text);
	}

	@When("user enter current password {string}")
	public static void user_enter_current_password(String text) {
	    inputcurrentpassword(text);
	}

	@When("user enter confirm password {string}")
	public static void user_enter_confirm_password(String text) {
	    inputconfirmpassword(text);
	}

	@Then("user click on save")
	public static void user_click_on_save() {
	    clickSaveButton();
	}
}
