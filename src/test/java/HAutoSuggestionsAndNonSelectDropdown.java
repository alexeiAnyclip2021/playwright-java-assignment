import com.microsoft.playwright.*;
import lombok.extern.slf4j.Slf4j;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

@Slf4j
public class HAutoSuggestionsAndNonSelectDropdown {

    Playwright pw;
    Browser browser;
    Page page;

    @BeforeMethod
    public void setUp() {
        pw = Playwright.create();
        browser = pw.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setChannel("chrome").setSlowMo(500));
        page = browser.newPage();
    }

    @AfterMethod
    public void tearDown() {
        if (page != null) page.close();
        if (browser != null) browser.close();
        if (pw != null) pw.close();
    }

    @Test
    public void testAutoSuggestions() {
        page.navigate("https://www.google.com");

        page.locator("xpath=//textarea[@title='Search']").fill("playwright");

        Locator locator = page.locator("xpath=//ul[@role='listbox']//li");
        log.info(String.valueOf(locator.count()));

        for (int i = 0; i < locator.count(); i++) {
            log.info(locator.nth(i).innerText());
            if(locator.nth(i).innerText().contains("python")){
                locator.nth(i).click();
                break;
            }
        }

        page.waitForTimeout(1);
    }

}
