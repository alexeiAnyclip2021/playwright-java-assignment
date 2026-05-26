package gettingstarted;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


public class DiffBrowsers {

    private static final Logger log = LoggerFactory.getLogger(DiffBrowsers.class);

    public static void main(String[] args) {
        Playwright pw = Playwright.create();
//        pw.chromium().launch();
//        BrowserType browserType = pw.firefox(); // = Nightly
//        BrowserType browserType = pw.webkit(); //  = Safari ?
        BrowserType browserType = pw.chromium();

        /**
         * Once chromium() is set in BrowserType, adding .setChannel("chrome") to Browser will set it to Chrome
         * Available channels are chrome, msedge, chrome-beta, msedge-beta, chrome-dev, msedge-dev, chrome-canary, msedge-canary
         */
        Browser browser = browserType.launch(new BrowserType.LaunchOptions().setHeadless(false).setChannel("chrome"));
        Page page = browser.newPage();
        page.navigate("https://alexeiisram.wixsite.com/alexonrecord");

        String pageTitle = page.title();

        log.info("Page title is {}", pageTitle);

        page.close();
        browser.close();
        pw.close();
    }
}
