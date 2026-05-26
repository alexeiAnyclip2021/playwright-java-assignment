import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;
import lombok.extern.slf4j.Slf4j;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import com.microsoft.playwright.Page;

@Slf4j
public class JAlerts {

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
    public void singleAlert() {
        page.navigate("https://the-internet.herokuapp.com/");

        page.getByRole(AriaRole.LINK,
                        new Page.GetByRoleOptions().setName("JavaScript Alerts"))
                .click();

        /** TO CAPTURE THE ALERT MSG RUN DIALOG BEFORE THE "CLICK FOR..." BTN CLICK
         * THIS ALSO HANDLES THE ACTIONS WITHIN THE ALERT */
        page.onDialog(dialog -> {
            String message = dialog.message();
            log.info("Alert's message: {}", message);
            Assert.assertEquals(message, "I am a JS Alert");
            dialog.accept();
        });
        page.getByRole(AriaRole.BUTTON,
                        new Page.GetByRoleOptions().setName("Click for JS Alert"))
                .click();
        String resultJSAlert = page.locator("#result").textContent();
        log.info("Click for JS Alert + OK => RESULT: {}", resultJSAlert);
        Assert.assertEquals(resultJSAlert, "You successfully clicked an alert");
    }

    @SuppressWarnings("LoggingSimilarMessage")
    @Test
    public void multipleAlertsHandling() throws InterruptedException {

        page.navigate("https://the-internet.herokuapp.com/");

        page.getByRole(AriaRole.LINK,
                        new Page.GetByRoleOptions().setName("JavaScript Alerts"))
                .click();

        /** Click for JS Alert */

        /** TO CAPTURE THE ALERT MSG RUN DIALOG BEFORE THE "CLICK FOR..." BTN CLICK
         * THIS ALSO HANDLES THE ACTIONS WITHIN THE ALERT */
        page.onceDialog(dialog -> {
            String message = dialog.message();
            log.info("Alert's message: {}", message);
            Assert.assertEquals(message, "I am a JS Alert");
            dialog.accept();
        });

        page.getByRole(AriaRole.BUTTON,
                        new Page.GetByRoleOptions().setName("Click for JS Alert"))
                .click();

        String resultJSAlert = page.locator("#result").textContent();
        log.info("Click for JS Alert + OK => RESULT: {}", resultJSAlert);
        Assert.assertEquals(resultJSAlert, "You successfully clicked an alert");

        /**___________________________*/
        /** Click for JS Confirm + OK */
        /**___________________________*/

        page.onceDialog(dialog -> {
            String msg = dialog.message();
            log.info("Alert's message: {}", msg);
            Assert.assertEquals(msg, "I am a JS Confirm");
            dialog.accept();
        });

        page.getByRole(AriaRole.BUTTON,
                        new Page.GetByRoleOptions().setName("Click for JS Confirm"))
                .click();

        String resultJSConfirmOk = page.locator("#result").textContent();
        log.info("Click for JS Confirm + OK => RESULT: {}", resultJSConfirmOk);
        Assert.assertEquals(resultJSConfirmOk, "You clicked: Ok");

        /**___________________________
         Click for JS Confirm + Cancel
         ______________________________*/

        page.onceDialog(dialog -> {
            String message = dialog.message();
            log.info("Alert's message: {}", message);
            Assert.assertEquals(message, "I am a JS Confirm");
            dialog.dismiss();
        });

        page.getByRole(AriaRole.BUTTON,
                        new Page.GetByRoleOptions().setName("Click for JS Confirm"))
                .click();

        String resultJSConfirmCancel = page.locator("#result").textContent();
        log.info("Click for JS Confirm + Cancel => RESULT: {}", resultJSConfirmCancel);
        Assert.assertEquals(resultJSConfirmCancel, "You clicked: Cancel");

        /**___________________________
         Click for JS prompt + OK
         ______________________________*/

        String text = "text";
        page.onceDialog(dialog -> {
            String message = dialog.message();
            log.info("Alert's message: {}", message);
            Assert.assertEquals(message, "I am a JS prompt");
            dialog.accept(text);
        });

        page.getByRole(AriaRole.BUTTON,
                new Page.GetByRoleOptions().setName("Click for JS Prompt")).click();

        String resultJSPromptOk = page.locator("#result").textContent();
        log.info("Click for JS Prompt + OK => RESULT: {}", resultJSPromptOk);
        Assert.assertEquals(resultJSPromptOk, "You entered: " + text);

        /**___________________________
         Click for JS prompt + Cancel
         ______________________________*/

        page.onceDialog(dialog -> {
            String message = dialog.message();
            log.info("Alert's message: {}", message);
            Assert.assertEquals(message, "I am a JS prompt");
            dialog.dismiss();
        });

        page.getByRole(AriaRole.BUTTON,
                new Page.GetByRoleOptions().setName("Click for JS Prompt")).click();

        String resultJSPromptCancel = page.locator("#result").textContent();
        log.info("Click for JS Prompt + OK => RESULT: {}", resultJSPromptCancel);
        Assert.assertEquals(resultJSPromptCancel, "You entered: " + "null");
    }

    @Test
    public void practiceCreateNewCat() {

        // for https://freelance-learn-automation.vercel.app/login Nameqazwsx
        // for https://freelance-learn-automation.vercel.app/login Nameqazwsx@email.com
        // for https://freelance-learn-automation.vercel.app/login Nameqazwsxpassword

        page.navigate("https://freelance-learn-automation.vercel.app/login");


    }
}
