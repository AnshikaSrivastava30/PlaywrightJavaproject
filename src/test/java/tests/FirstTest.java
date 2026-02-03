package tests;


import base.BaseTest;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import org.testng.annotations.Test;


public class FirstTest extends BaseTest {
@Test
public void verifyTitle() {
        System.out.println("Verifying title...");
        page.navigate("https://google.com/ncr");
        //handle cookie popup if it appears
        if(page.isVisible("button:has-text('Accept all')")) {
            page.click("button:has-text('Accept all')");
        }
        String title = page.title();
        assert title.equals("Google") : "Title does not match!";
    }

//    public static void main(String[] args) {
//        System.out.println("Hello, World!");
//        try(Playwright playwright = Playwright.create()) {
//            Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
//            Page page = browser.newPage();
//            page.navigate("https://google.com");
//            System.out.println("Page title: " + page.title());
//            browser.close();
//        }
//
//    }
}
