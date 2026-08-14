package utilities;

import com.microsoft.playwright.*;
import java.io.File;

public class PlaywrightFactory {

    private static Playwright playwright;
    private static Browser browser;
    private static BrowserContext context;
    private static Page page;

    public static void initBrowser() {

        // Create temporary directory for Playwright
        String tempDir = System.getProperty("user.dir")
                + File.separator + "target"
                + File.separator + "temp";

        new File(tempDir).mkdirs();
        System.setProperty("java.io.tmpdir", tempDir);

        // Load configuration
        ConfigReader.loadProperties();

        // Get browser from config.properties
        String browserName = ConfigReader.getProperty("browser");

        if (browserName == null || browserName.isEmpty()) {
            browserName = "chromium";
        }

        // Start Playwright
        playwright = Playwright.create();

        // Open selected browser
        if ("firefox".equalsIgnoreCase(browserName)) {

            browser = playwright.firefox().launch(
                    new BrowserType.LaunchOptions().setHeadless(false)
            );

        } else if ("webkit".equalsIgnoreCase(browserName)) {

            browser = playwright.webkit().launch(
                    new BrowserType.LaunchOptions().setHeadless(false)
            );

        } else {

            browser = playwright.chromium().launch(
                    new BrowserType.LaunchOptions().setHeadless(false)
            );
        }

        // Create browser context and page
        context = browser.newContext();
        page = context.newPage();

        // Get URL from config.properties
        String appUrl = ConfigReader.getProperty("url");

        // Print URL so we can verify what is being read
        System.out.println("URL FROM CONFIG = " + appUrl);

        // If URL is missing, use Google
        if (appUrl == null || appUrl.isEmpty()) {
            appUrl = "https://www.google.com";
        }

        // Open application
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