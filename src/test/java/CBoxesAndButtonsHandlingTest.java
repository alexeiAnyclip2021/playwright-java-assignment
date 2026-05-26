import com.microsoft.playwright.*;

import com.microsoft.playwright.assertions.PlaywrightAssertions;
import lombok.extern.slf4j.Slf4j;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;


@SuppressWarnings("DanglingJavadoc")
@Slf4j
public class CBoxesAndButtonsHandlingTest {

//    private static final Logger log = LoggerFactory.getLogger(TryFinTest.class);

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
    public void test() {
        String expectedPageTitle = "Learn Automation Courses";

        page.navigate("https://freelance-learn-automation.vercel.app/login");

        /**
         * Verifying page title
         */
        String pageTitle = page.title();
        log.info("Page title is {}", pageTitle);
        PlaywrightAssertions.assertThat(page).hasTitle(expectedPageTitle);

        /**
         * moving to Signup page by click
         */
        page.getByText("New user? Signup").click();

        /**
         * //button[@type='submit']
         * Validating Submit button status
         */
        Locator signUpBtn = page.locator("xpath=//button[@type='submit']");
        PlaywrightAssertions.assertThat(signUpBtn).isDisabled();


        page.locator("#name").fill("Name");
        page.locator("#email").fill("name_" + System.currentTimeMillis() + "@email.com");
        page.locator("#password").fill("password");

        /** //*[@id="signup_container"]/form/div/div[1]/div[1]/label
         //label[text()='Selenium']//preceding::input[1] - a way to pinpoint input by label in case where are multiple
         inputs available and goal is to avoid the random name/id/val
         CHECKBOX
         */

        Locator checkboxSelenium = page.locator("//label[text()='Selenium']//preceding::input[1]");
//        PlaywrightAssertions.assertThat(checkboxSelenium).isChecked();
        if (!checkboxSelenium.isChecked()) {
            checkboxSelenium.click();
        }
        PlaywrightAssertions.assertThat(checkboxSelenium).isChecked();

        Locator checkboxPlaywright = page.locator("//label[text()='Playwright']//preceding::input[1]");
        if (!checkboxPlaywright.isChecked()) {
            checkboxPlaywright.click();
        }
        PlaywrightAssertions.assertThat(checkboxPlaywright).isChecked();

        /** RADIO BTN */
        if (!page.locator("//input[@value='Male']").isChecked()) {
            page.locator("//input[@value='Male']").click();
        }

        /** DROPDOWN - single select option*/

        page.locator("#state").selectOption("Goa");

        /** DROPDOWN - multi select option*/

        page.locator("#hobbies").selectOption(new String[]{"Reading", "Playing"});

        /**
         * Validating Submit button status
         */
        signUpBtn = page.locator("xpath=//button[@type='submit']");
        PlaywrightAssertions.assertThat(signUpBtn).isEnabled();

        signUpBtn.click();
        page.waitForTimeout(1);


    }
}
