package gettingstarted;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;


public class BaseChromium {

    public static void main(String[] args) {
        Playwright pw = Playwright.create();
//        pw.chromium().launch();
        BrowserType browserType = pw.chromium();
        Browser browser = browserType.launch(new BrowserType.LaunchOptions().setHeadless(false));
        Page page = browser.newPage();
        page.navigate("https://alexeiisram.wixsite.com/alexonrecord");

        String pageTitle = page.title();

        page.close();
        browser.close();
        pw.close();
    }
}
