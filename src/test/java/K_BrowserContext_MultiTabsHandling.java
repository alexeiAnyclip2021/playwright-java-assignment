import com.microsoft.playwright.*;
import lombok.extern.slf4j.Slf4j;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

@Slf4j
public class K_BrowserContext_MultiTabsHandling {

    Playwright pw;
    Browser browser;
    BrowserContext context;
    Page page;

    @BeforeMethod
    public void setUp() {
        pw = Playwright.create();
        browser = pw.chromium().launch(new BrowserType.LaunchOptions()
                .setChannel("chrome")
                .setHeadless(false)
                .setSlowMo(500));
        context = browser.newContext();
        page = context.newPage();
    }

    @AfterClass
    public void tearDown() {
        if (page != null) page.close();
        if (browser != null) browser.close();
        if (pw != null) pw.close();
    }

    @Test
    public void multipleWin() {

        page.navigate("https://freelance-learn-automation.vercel.app/login");

        Page newPage = context.waitForPage(()->{
            page.locator("a[href='https://youtube.com/MukeshOtwani']").nth(0).click();
        });

        String channelName = newPage.locator(".dynamicTextViewModelH1").innerText();
//        page.locator("a[href='https://youtube.com/MukeshOtwani']").nth(0).click();

        log.info(channelName);

        page.bringToFront();
        String originalPageTitle = page.title();

        newPage.bringToFront();
        newPage.close();

        log.info(originalPageTitle);

        page.waitForTimeout(1);
    }


}
