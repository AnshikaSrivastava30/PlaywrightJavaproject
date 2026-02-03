package base;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {

    protected Playwright playwright;
    protected Browser browser;
    protected Page page;
@BeforeMethod
    public void setup() {
        System.out.println("BaseTest setup");
        playwright = Playwright.create();
        browser = playwright.chromium().launch(
                new BrowserType.LaunchOptions().setHeadless(false));
        page = browser.newPage();

    }

    @AfterMethod
    public void teardown() {
        System.out.println("BaseTest teardown");
        if (browser != null) {
            browser.close();
        }
        if (playwright != null) {
            playwright.close();

        }
    }
}
