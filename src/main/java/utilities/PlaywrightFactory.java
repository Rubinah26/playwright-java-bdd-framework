package utilities;

import com.microsoft.playwright.*;
import java.io.File;

public class PlaywrightFactory {

    private static Playwright playwright;
    private static Browser browser;
    private static BrowserContext context;
    private static Page page;

    public static void initBrowser() {
        // Force temporary artifacts to write to a dedicated local directory
        String tempDir = System.getProperty("user.dir") + File.separator + "target" + File.separator + "temp";
        new File(tempDir).mkdirs();
        System.setProperty("java.io.tmpdir", tempDir);

        ConfigReader.loadProperties();

        String browserName = ConfigReader.getProperty("browser");
        if (browserName == null) {
            browserName = "chromium";
        }

        playwright = Playwright.create();

        if ("firefox".equalsIgnoreCase(browserName)) {
            browser = playwright.firefox().launch(new BrowserType.LaunchOptions().setHeadless(false));
        } else if ("webkit".equalsIgnoreCase(browserName)) {
            browser = playwright.webkit().launch(new BrowserType.LaunchOptions().setHeadless(false));
        } else {
            browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        }

        context = browser.newContext();
        page = context.newPage();

        String appUrl = ConfigReader.getProperty("url");
        if (appUrl == null || appUrl.isEmpty()) {
            appUrl = "https://www.saucedemo.com";
        }

        page.navigate(appUrl);
    }

    public static Page getPage() {
        return page;
    }

    public static void closeBrowser() {
        if (page != null) {
            page.close();
            page = null;
        }
        if (context != null) {
            context.close();
            context = null;
        }
        if (browser != null) {
            browser.close();
            browser = null;
        }
        if (playwright != null) {
            playwright.close();
            playwright = null;
        }
    }
}
// The PlaywrightFactory is responsible for creating and managing the Playwright browser.
//
//Instead of opening the browser separately in every test, we keep the browser setup in one place.
// Later, our test classes can simply call the factory and get the Page object.
//
//This makes the framework reusable and easier to maintain