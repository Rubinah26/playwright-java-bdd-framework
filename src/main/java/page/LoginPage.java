package page;
import com.microsoft.playwright.Page;

public class LoginPage {


        private Page page;

        public LoginPage(Page page) {
            this.page = page;
        }

        public void enterUsername(String username) {
            page.locator("#username").fill(username);
        }

        public void enterPassword(String password) {
            page.locator("#password").fill(password);
        }

        public void clickLogin() {
            page.locator("#login").click();
        }
    }
//LoginPage is our Page Object class. We keep the login page locators and actions in one place.

       // So, instead of putting locators directly inside the step definitions, the step definitions will call methods like enterUsername(), enterPassword(), and clickLogin().

//This makes the framework cleaner, reusable, and easier to maintain.