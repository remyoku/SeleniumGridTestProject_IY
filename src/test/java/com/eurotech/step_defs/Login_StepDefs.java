package com.eurotech.step_defs;

import com.eurotech.pages.DashboardPage;
import com.eurotech.pages.LoginPage;
import com.eurotech.utilities.ConfigurationReader;
import com.eurotech.utilities.Driver;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Login_StepDefs {

    LoginPage loginPage = new LoginPage();
    DashboardPage dashboardPage = new DashboardPage();
    @Given("The user is on the login page")
    public void the_user_is_on_the_login_page() {
        Driver.get().get(ConfigurationReader.get("url"));
    }
    @When("The user enters valid credentials {string} and {string}")
    public void the_user_enters_valid_credentials_and(String email, String password) {
        loginPage.login(email, password);
    }
    @Then("The user should be able to see {string} on the dashboard page")
    public void the_user_should_be_able_to_see_on_the_dashboard_page(String username) {
      dashboardPage.verifyUsername(username);
    }

}
