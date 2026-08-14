package stepDefinitions;

import io.cucumber.java.en.When;
import page.LoginPage;
import utilities.PlaywrightFactory;

public class LoginSteps {
    private LoginPage loginPage;

    public LoginSteps() {
        loginPage = new LoginPage(PlaywrightFactory.getPage());
    }

    @When("I search for {string} on Google")
    public void iSearchForOnGoogle(String searchText) {
        loginPage.searchGoogle(searchText);
    }
}




