package stepDefinitions;

import io.cucumber.java.en.*;
import page.LoginPage;
import utilities.PlaywrightFactory;

public class LoginSteps {

    private LoginPage loginPage;

    @Given("I am on the login page")
    public void i_am_on_the_login_page() {
        // This fetches the page created by the Hook.
        loginPage = new LoginPage(PlaywrightFactory.getPage());
    }
    @When("I enter username {string}")
    public void i_enter_username(String username) {
        loginPage.enterUsername(username);
    }

    @When("I enter password {string}")
    public void i_enter_password(String password) {
        loginPage.enterPassword(password);
    }

    @When("I click on the login button")
    public void i_click_on_the_login_button() {
        loginPage.clickLogin();
    }
}
//In my LoginSteps class, I use Java, Cucumber, and Playwright.
// Cucumber connects my feature-file steps to the Java step definitions,
// and Playwright performs the actual browser automation.
// I use the Page Object Model to keep locators inside the LoginPage class.
// Encapsulation helps me hide those implementation details and expose only reusable methods like
// enterUsername(), enterPassword(), and clickLogin(). This keeps my framework clean, reusable, and easy to maintain.”