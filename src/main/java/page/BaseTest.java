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
