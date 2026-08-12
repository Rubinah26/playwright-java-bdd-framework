package stepDefinitions;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import com.microsoft.playwright.Page;
import utilities.PlaywrightFactory;

public class Hooks {

    @Before
    public void setUp() {
        PlaywrightFactory.initBrowser();
    }

    @After
    public void tearDown(Scenario scenario) {
        try {
            if (scenario.isFailed()) {
                Page page = PlaywrightFactory.getPage();
                if (page != null && !page.isClosed()) {
                    byte[] screenshot = page.screenshot();
                    scenario.attach(screenshot, "image/png", scenario.getName());
                }
            }
        } catch (Exception e) {
            System.err.println("Failed to capture screenshot: " + e.getMessage());
        } finally {
            PlaywrightFactory.closeBrowser();
        }
    }
}