package stepDefinitions;

import com.microsoft.playwright.Page;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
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

                    scenario.attach(
                            screenshot,
                            "image/png",
                            scenario.getName()
                    );
                }
            }


            Thread.sleep(5000);

        } catch (Exception e) {

            System.err.println(
                    "Failed during test cleanup: " + e.getMessage()
            );

        } finally {
            PlaywrightFactory.closeBrowser();
        }
    }
}