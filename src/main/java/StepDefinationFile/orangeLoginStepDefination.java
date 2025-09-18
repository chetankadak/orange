package StepDefinationFile;

import OrangePages.orangeLoginPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;

public class orangeLoginStepDefination extends orangeLoginPage{

	@Given("User should be login page")
	public static void User_should_be_login_page() {
		browserInitzation(browser, URL);
		
	}
	
	@When("user enter valid username {string}")
	public static void user_enter_valid_username(String text) {
		inputUsername(text);
	}
	
	@And("user enter valid password {string}")
	public static void user_enter_valid_password(String text) {
		inputPassword(text);
	}
	
	@And("Click on login")
	public static void Click_on_login() {
        clickLogin();		
	}
}
