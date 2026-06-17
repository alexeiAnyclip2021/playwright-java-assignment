import base.TestBase;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.assertions.PlaywrightAssertions;
import com.microsoft.playwright.options.AriaRole;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.nio.file.Paths;

public class PVideoRecordingTests extends TestBase {

    String url = "https://naukri.com";
    Browser.NewContextOptions options = new Browser.NewContextOptions()
            .setRecordVideoSize(500, 500)
            .setRecordVideoDir(Paths.get("videos/"));

    @BeforeMethod
    public void setUp() {
        setUp("chrome", false, 500, options);
    }

    @Test
    public void test() {
        page.navigate(url);

        Locator searchField = page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Enter skills / designations / companies"));
        searchField.fill("aquanaut");

        Locator searchBtn = page.getByText("Search", new Page.GetByTextOptions().setExact(true));
        searchBtn.click();

        Locator noResultsFoundMsg = page.getByText("No results found", new Page.GetByTextOptions().setExact(true));
        PlaywrightAssertions.assertThat(noResultsFoundMsg).containsText("No results found");

        /**
         * The location of all video recording assosiated with this class ca be found via
         * page.video().path().toString()
         */

        page.waitForTimeout(500);
    }
}
