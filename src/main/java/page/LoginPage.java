package page;

import com.microsoft.playwright.Page;

public class LoginPage {

    private Page page;

    public LoginPage(Page page) {
        this.page = page;
    }

    public void searchGoogle(String text) {
        page.locator("input[name='q'], textarea[name='q']").first().fill(text);
        page.keyboard().press("Enter");
    }
}
