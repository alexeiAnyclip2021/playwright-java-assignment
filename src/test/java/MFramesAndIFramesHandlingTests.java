import base.TestBase;
import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;
import lombok.extern.slf4j.Slf4j;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.List;
import java.util.regex.Pattern;

@SuppressWarnings("DanglingJavadoc")
@Slf4j
public class MFramesAndIFramesHandlingTests extends TestBase {

    private static final String IFRAME_TESTER_URL = "https://iframetester.com/";
    private static final String URL_INSIDE_I_FRAME = "https://freelance-learn-automation.vercel.app/login";

    @BeforeMethod
    public void setUp() {
        setUp("chrome", false, 1000, "--start-maximized");
    }

    private void renderIFrame() {

        page.navigate(IFRAME_TESTER_URL);
        page.locator("#url-search").fill(URL_INSIDE_I_FRAME);
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Render iframe")).click();
    }

    private FrameLocator appFrame(){
        return page.frameLocator("#iframe-window");
    }

    @Test
    public void usingFrameLocator() {
        renderIFrame();
        List<Frame> frames = page.frames();
        log.info("total frames: {}", frames.size());

        appFrame().getByRole(AriaRole.IMG, new FrameLocator.GetByRoleOptions().setName("menu")).click();

        /** one-liner */
//        page.frameLocator("#iframe-window").locator("//div[@class='navbar-menu-links']").click();

        appFrame().getByText("Home").click();

        appFrame().locator("button").filter(new Locator.FilterOptions().setHasText("Add to Cart")).first().click();
        appFrame().locator("button.auth-btn.login-btn").click();
        appFrame().getByRole(AriaRole.TEXTBOX, new FrameLocator.GetByRoleOptions().setName("Enter Email")).fill("abc@cba.a");
    }

    @Test
    public void usingFrameByName() {
        renderIFrame();
        page.frame("MUST HAVE NAME");
        /** */
    }

    @Test
    public void usingFrameByURL() {

        renderIFrame();
        Pattern framePattern = Pattern.compile(".*vercel\\.app/login/?$");
        page.waitForCondition(() -> page.frameByUrl(framePattern) != null);

        Frame iframe = page.frames().stream()
                .filter(f -> f.url().matches(String.valueOf(framePattern)))
                .filter(f -> f.getByRole(AriaRole.IMG,
                        new Frame.GetByRoleOptions().setName("menu")).count() > 0)
                .findFirst()
                .orElseThrow();

        iframe.getByRole(AriaRole.IMG, new Frame.GetByRoleOptions().setName("menu"))
                .click();
    }
}
