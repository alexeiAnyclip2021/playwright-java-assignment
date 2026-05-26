import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;
import lombok.extern.slf4j.Slf4j;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.List;

@Slf4j
public class L_BrowserContext_MultiWinHandling {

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
        if (context != null) context.close();
        if (pw != null) pw.close();
    }

    @Test
    public void multipleWin() {

        page.navigate("https://freelance-learn-automation.vercel.app/login");

        Locator loginContainer = page.locator("#login_container");

        Locator socialLinks = loginContainer.locator("//div[@class='social-btns'] //a");
        log.info(String.valueOf(socialLinks.count()));

        for (int i = 0; i < socialLinks.count(); i++) {
            int index = i;

            String href = socialLinks.nth(index).getAttribute("href");
            log.info("href: {}", href);

            context.waitForPage(() -> socialLinks.nth(index).click());
        }

        List<Page> pages = context.pages();

        for (Page p : pages) {
            if (p.title().contains("Facebook")) {
                p.bringToFront();
                checkAndClosePopUp(p);
                p.locator("#posts").click();
                break;
            }
        }

//        Page newPage = context.waitForPage(()->{
//            page.locator("a[href='https://youtube.com/MukeshOtwani']").nth(0).click();
//        });


    }

    private void checkAndClosePopUp(Page p) {
        Locator closePopupBtn = p.getByRole(
                AriaRole.BUTTON,
                new Page.GetByRoleOptions().setName("Close")
        );

        if (closePopupBtn.count() > 0 && closePopupBtn.first().isVisible()) {
            closePopupBtn.first().click();
        }
    }


}
