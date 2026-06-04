import base.TestBase;
import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;
import lombok.extern.slf4j.Slf4j;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.FreelanceLearnAutomationLoginPage;

import java.util.List;

@Slf4j
public class LBrowserContextMultiWinHandlingTest extends TestBase {

    FreelanceLearnAutomationLoginPage loginPage;

    @BeforeMethod
    public void setUp(){
        setUp("chrome", false, 1000);
        loginPage = new FreelanceLearnAutomationLoginPage(page);

    }

    @Test
    public void multipleWin() {

        loginPage.open();

        Locator socialLinks = loginPage.getSocialLinks();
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
