import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.FilePayload;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import java.nio.charset.StandardCharsets;

import java.nio.file.Path;

public class IUploadFilesTest {
    Playwright pw;
    Browser browser;
    Page page;

    @BeforeMethod
    public void setUp() {
        pw = Playwright.create();
        browser = pw.chromium().launch(new BrowserType.LaunchOptions()
                .setHeadless(false)
                .setChannel("chrome")
                .setSlowMo(500));
        page = browser.newPage();

    }

    @AfterMethod
    public void tearDown() {
        if (page != null) page.close();
        if (browser != null) browser.close();
        if (pw != null) pw.close();
    }

    @Test
    public void testUploadFiles() {

        page.navigate("https://the-internet.herokuapp.com/upload");

//        page.getByText("Continue with Google").click();

        page.locator("#file-upload").setInputFiles(Path.of(System.getProperty("user.dir") + "/files/test.docx"));

        /** To upload multiple files:
         Path []files = {
         Path.of(System.getProperty("user.dir")+"/files/test.docx"),
         Path.of("/Users/qamauto/Documents/test2.docx")
         };
         page.locator("#file-upload").setInputFiles(files);
         or a one-liner:
         page.locator("#file-upload").setInputFiles(new Path[]{
         Path.of(System.getProperty("user.dir")+"/files/test.docx"),
         Path.of("/Users/qamauto/Documents/test2.docx")
         };
         )
         to remove:
         page.locator("#file-upload").setInputFiles()
         */

        // to remove:
        page.locator("#file-upload").setInputFiles(new Path[0]);

        /** Upload buffer from memory
        Very useful for:
                avoiding test resource files
                generating dynamic content
                testing uploads quickly
                CI/CD portability */
        page.locator("#file-upload").setInputFiles(new FilePayload(
                "file.txt",
                "text/plain",
                "this is test".getBytes(StandardCharsets.UTF_8)));

        page.locator("#file-submit").click();

        page.waitForTimeout(1);
    }
}
