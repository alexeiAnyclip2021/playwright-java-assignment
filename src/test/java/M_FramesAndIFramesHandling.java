import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;
import lombok.extern.slf4j.Slf4j;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.Arrays;
import java.util.List;
import java.util.regex.Pattern;

@Slf4j
public class M_FramesAndIFramesHandling {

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
                .setSlowMo(1000)
                .setArgs(Arrays.asList("--start-maximized")));
        context = browser.newContext(new Browser.NewContextOptions()
                .setViewportSize(null));
        page = context.newPage();
    }

    @AfterClass
    public void tearDown() {
        if (page != null) page.close();
        if (browser != null) browser.close();
        if (context != null) context.close();
        if (pw != null) pw.close();
    }

    public void renderIFrame(){
        String urlInsideIFrame = "https://freelance-learn-automation.vercel.app/login";

        page.navigate("https://iframetester.com/");
        page.locator("#url-search").fill(urlInsideIFrame);
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Render iframe")).click();
    }

    @Test
    public void usingFrameLocator() {
        renderIFrame();
        List<Frame> frames = page.frames();
        log.info("total frames: {}", frames.size());

        FrameLocator frame = page.frameLocator("#iframe-window");

        frame.getByRole(AriaRole.IMG, new FrameLocator.GetByRoleOptions().setName("menu")).click();

        /** one-liner */
//        page.frameLocator("#iframe-window").locator("//div[@class='navbar-menu-links']").click();

        frame.getByText("Home").click();
        frame.locator("button").filter(new Locator.FilterOptions().setHasText("Add to Cart")).first().click();
        frame.locator("button.auth-btn.login-btn").click();
        frame.getByRole(AriaRole.TEXTBOX, new FrameLocator.GetByRoleOptions().setName("Enter Email")).fill("abc@cba.a");


        page.waitForTimeout(1);
    }

    @Test
    public void usingFrameByName(){
        renderIFrame();
        page.frame("MUST HAVE NAME");
        /** */
    }

    @Test
    public void usingFrameByURL(){
        renderIFrame();
        Pattern framePattern = Pattern.compile(".*vercel\\.app/login/?$");
//        String frameURL = "https://freelance-learn-automation.vercel.app/login";

        page.waitForCondition(() -> page.frameByUrl(framePattern) != null);

//        Frame iframe = page.frameByUrl(framePattern);
//        iframe.waitForLoadState();

        Frame iframe = page.frames().stream()
                .filter(f -> f.url().matches(String.valueOf(framePattern)))
                .filter(f -> f.getByRole(AriaRole.IMG,
                        new Frame.GetByRoleOptions().setName("menu")).count() > 0)
                .findFirst()
                .orElseThrow();

        iframe.getByRole(AriaRole.IMG, new Frame.GetByRoleOptions().setName("menu"))
                .click();

        iframe.waitForTimeout(1);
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
