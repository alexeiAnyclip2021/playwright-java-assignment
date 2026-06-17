import base.TestBase;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import static utils.ScreenshotUtils.captureElementShot;
import static utils.ScreenshotUtils.captureScreenShot;

public class PScreenshotTests extends TestBase {

    String url = "https://naukri.com";

    @BeforeMethod
    public void setUp() {
        setUp("chrome", false, 1000);
    }

    @Test
    public void test() {
        page.navigate(url);

//        byte[] arr = page.screenshot();

        captureScreenShot(page, true);
//        byte[] arr = page.screenshot(new Page.ScreenshotOptions().setFullPage(true).setPath(Paths.get("scrsh2.png")));

//        System.out.println(Base64.getEncoder().encodeToString(arr));

        captureScreenShot(page, false, getClass().getSimpleName());

        Locator locator = page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Register"));

        captureElementShot(getClass().getSimpleName(), "RegisterBtn", locator);
//        page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions()
//                .setName("Register"))
//                .screenshot(new Locator.ScreenshotOptions().setPath(Paths.get("scrsh3.png")));
        // page.getByRole(AriaRole.LINK.setName("Register"))
    }
}
