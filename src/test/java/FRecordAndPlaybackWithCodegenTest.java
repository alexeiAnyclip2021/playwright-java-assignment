import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;
import lombok.extern.slf4j.Slf4j;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;


@SuppressWarnings("DanglingJavadoc")
@Slf4j
public class FRecordAndPlaybackWithCodegenTest {

    Playwright pw;
    Browser browser;
    Page page;

    @BeforeMethod
    public void setUp() {
        pw = Playwright.create();
//        browser = pw.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setChannel("chrome").setSlowMo(500));
//        page = browser.newPage();
    }

    @AfterMethod
    public void tearDown() {
        if (page != null) page.close();
        if (browser != null) browser.close();
        if (pw != null) pw.close();
    }

    @Test
    public void codegen() {

        /** mvn exec:java -e -D exec.mainClass=com.microsoft.playwright.CLI -D exec.args="codegen demo.playwright.dev/todomvc"
         * to control view port add : --viewport-size='800,600' ==
         * mvn exec:java -e -D exec.mainClass=com.microsoft.playwright.CLI -D exec.args="codegen --viewport-size='800,600' https://freelance-learn-automation.vercel.app/login"
         * to emulate devices add: --device='Galaxy S9+'
         * to emulate geolocation, language and timezone: --timezone='Europe/Rome' --geolocation='41.890221,12.492348' --lang='it-IT'
         * to preserve authenticated state: --save-storage=auth.json ==
         * mvn exec:java -e -D exec.mainClass=com.microsoft.playwright.CLI -D exec.args="codegen https://freelance-learn-automation.vercel.app/login --save-storage=auth.json" ==
         * => auth.json created
         * to reuse (Load authenticated state): --load-storage=auth.json
         * */

        Browser browser = pw.chromium().launch(new BrowserType.LaunchOptions()
                .setHeadless(false));
        BrowserContext context = browser.newContext();
        Page page = context.newPage();
        page.navigate("https://freelance-learn-automation.vercel.app/login");

        assertThat(page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName("Sign In"))).isVisible();

        page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Enter Email")).click();
        page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Enter Email")).fill("one_click123@mail.com");

        page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Enter Password")).click();
        page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Enter Password")).fill("passwordOneClick");

        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Sign in")).click();

        assertThat(page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName("error USER Email Doesn't Exist"))).isVisible();

        page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("New user? Signup")).click();
        page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Name")).click();
        page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Name")).fill("random_user");

        page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Name")).press("Tab");

        page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Email")).fill("random_user@randommail.com");

        page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Email")).press("Tab");

        page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Password must be atleast 6")).fill("asdfasdf");

        page.getByRole(AriaRole.CHECKBOX, new Page.GetByRoleOptions().setName("Selenium")).check();
        page.getByRole(AriaRole.CHECKBOX, new Page.GetByRoleOptions().setName("Playwright").setExact(true)).check();
        page.locator("#gender2").check();
        page.locator("#gender1").check();

        page.getByText("State:Select StateAndhra").click();
        page.locator("#state").selectOption("Mizoram");

        page.locator("#hobbies").selectOption("Playing");

        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Sign up")).click();
        page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName("Learn Automation Courses")).click();
        page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName("Selenium For Web Automation")).click();
        page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName("Selenium For Web Automation")).click();
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Add to Cart right arrow")).first().click();
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Cancel")).click();
        page.getByRole(AriaRole.IMG, new Page.GetByRoleOptions().setName("menu")).click();
        page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Practise")).click();
        page.getByRole(AriaRole.IMG, new Page.GetByRoleOptions().setName("menu")).click();
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Log in")).click();
        page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName("Connect with us")).click();

    }
}
