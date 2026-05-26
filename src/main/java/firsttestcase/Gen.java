package firsttestcase;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.assertions.PlaywrightAssertions;
import gettingstarted.DiffBrowsers;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Gen {
    private static final Logger log = LoggerFactory.getLogger(DiffBrowsers.class);

    public static void main(String[] args) {

        String expectedPageTitle = "Home | Alexonrecord";
        String partialPageTitle = "Alexonrecord";

        Playwright pw = Playwright.create();
//        pw.chromium().launch();
        BrowserType browserType = pw.chromium();
        Browser browser = browserType.launch(new BrowserType.LaunchOptions().setHeadless(false).setChannel("chrome"));

        Page page = browser.newPage();
        page.navigate("https://alexeiisram.wixsite.com/alexonrecord");

        String pageTitle = page.title();

        log.info("Page title is {}", pageTitle);

        PlaywrightAssertions.assertThat(page).hasTitle(partialPageTitle);

//        PlaywrightAssertions.assertThat(pageTitle.equals(expectedPageTitle));

        page.close();
        browser.close();
        pw.close();
    }

}
