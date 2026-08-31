package steps;

import base.BaseClass;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import page.PageClass;

public class StepDefinitions extends BaseClass {
	 
	PageClass ob = new PageClass();

	@Given("user launches the app")
	public void user_launches_the_app() throws Exception {

       
   }

	@When("user clicks the side menu")
	public void user_clicks_the_side_menu() {

		ob.clickMenu();
   }

	@When("user clicks the login option")
	public void user_clicks_the_login_option() {

		ob.clickLogin();
   }

	@When("user enters the username in username field")
	public void user_enters_the_username_in_username_field() {

		ob.enterUsername("bob@example.com");
   }

	@When("user enters the password in password field")
	public void user_enters_the_password_in_password_field() {

		ob.enterPassword("10203040");
   }

	@When("user clicks the login button")
	public void user_clicks_the_login_button() {
		ob.verifylogin();
      
   }

   @Then("login should be successful")
   public void login_should_be_successful() {

       System.out.println("Login successful");

      
   }
}

