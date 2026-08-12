package page;

import com.microsoft.playwright.Page;

public class BaseTest {
    protected Page page;

    public BaseTest(Page page) {
        this.page = page;
    }

    public String getPageTitle() {
        return page.title();
    }
}
//BaseTest is the common parent class for our test classes.

//It initializes the browser before the test starts and gets the Playwright Page object. Later, our step-definition classes can use this page object to interact with the application.

//This keeps the browser setup in one common place instead of repeating it in every test.