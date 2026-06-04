import base.TestBase;
import com.microsoft.playwright.Frame;
import com.microsoft.playwright.FrameLocator;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import lombok.extern.slf4j.Slf4j;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

@Slf4j
public class OShadowHandlingTests extends TestBase {

    // css selector inside shadow root only
    String pageURL = "https://selectorshub.com/xpath-practice-page/";

    @BeforeMethod
    public void setUp(){
        setUp("chrome", false, 1500);
    }

    @Test
    public void interactingWithElementsWithinShadowDom(){
        page.navigate(pageURL);

        Locator shadowRoot = page.locator("div#userName");

        shadowRoot.locator("#kils").fill("test");

        Locator nestedShadowRoot = shadowRoot.locator("div#app2");

        nestedShadowRoot.locator("#pizza").fill("classic");

        Locator parallelShadow = page.locator("div#userPass");

        // below expected to fail - closed == not to be attempted
//        parallelShadow.locator("#pwd").fill("password");

        page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Click to practice iframe inside shadow dom scenario")).click();

        shadowRoot.locator("#kils").fill("name");

        FrameLocator iframeWithinShadow = shadowRoot.frameLocator("#pact1");

        iframeWithinShadow.locator("#jex").fill("112");

        FrameLocator nestedIFrame = iframeWithinShadow.frameLocator("#pact3");

        nestedIFrame.locator("#glaf").fill("please!");

        nestedIFrame.locator("#close").click();

        page.waitForTimeout(1);
    }

}
