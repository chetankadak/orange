package StepDefinationFile;

import OrangePages.orangeContactDetails;
import io.cucumber.java.en.And;
import io.cucumber.java.en.When;

public class contactDetailStepDefination extends orangeContactDetails{

	@When("user click on My info")
	public static void user_click_on_My_info() {
		clickMyInfo();
	}
	
	@And("user click on contact details")
	public static void user_click_on_contact_details() {
		clickContactDetails();
	}
	
	@When("user enter street1 {string}")
	public void user_enter_street1(String text) {
	    inputStreet1(text);
	}

	@When("user enter street2 {string}")
	public void user_enter_street2(String text) {
	    inputStreet2(text);
	}

	@When("user enter city {string}")
	public void user_enter_city(String text) {
	    inputCity(text);
	}

	@When("user enter state {string}")
	public void user_enter_state(String text) {
	    inputState(text);
	}
	
	@When("user enter zipcode {string}")
	public static void user_enter_zipcode(String text) {
		inputPostalCode(text);
	}

	@When("user enter country {string}")
	public static void user_enter_country(String text) {
	    inputCountry(text);
	}
	
	@When("user enter Home {string}")
	public static void user_enter_home(String text) {
	   inputHome(text);
	}

	@When("user enter Mobile {string}")
	public static void user_enter_mobile(String text) {
	    inputMobile(text);
	}

	@When("user enter workemail {string}")
	public static void user_enter_workemail(String text) {
	    inputworkemail(text);
	}
	@When("user enter otheremail {string}")
	public static void user_enter_otheremail(String text) {
	    inputotheremail(text);
	}

	@When("user click on save button")
	public static void user_click_on_save_button() {
	    savebutton();
	}
}
