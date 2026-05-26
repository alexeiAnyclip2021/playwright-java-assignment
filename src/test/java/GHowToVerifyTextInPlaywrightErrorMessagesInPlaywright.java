import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.assertions.PlaywrightAssertions;
import lombok.extern.slf4j.Slf4j;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.regex.Pattern;

import static org.testng.Assert.*;

@Slf4j
public class GHowToVerifyTextInPlaywrightErrorMessagesInPlaywright {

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
    public void captutreAndVerifyText(){

        String expctd = "Email and Password is required";

        page.navigate("https://freelance-learn-automation.vercel.app/login");

        page.locator(".submit-btn").click();

        String msg1 = page.locator(".errorMessage").textContent();
        log.info("msg by .textContent(): {}", msg1);

        String msg2 = page.locator(".errorMessage").innerText();
        log.info("msg by .innerText(): {}", msg2);

        String msg3 = (String) page.evaluate("document.getElementsByClassName('errorMessage')[0].textContent");
        log.info("msg by js: {}", msg3);

        assertEquals(msg1, expctd);
        assertEquals(msg2, expctd);
        assertEquals(msg3, expctd);

        assertTrue(msg1.contains("Password is required"));
        assertTrue(msg2.contains("Email and Password"));
        assertTrue(msg3.contains("is required"));

        PlaywrightAssertions.assertThat(page.locator(".errorMessage")).containsText(expctd); // equals
        PlaywrightAssertions.assertThat(page.locator(".errorMessage")).containsText(Pattern.compile("Email")); // partial

        page.waitForTimeout(1);
    }

}
