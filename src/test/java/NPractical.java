
import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.WaitForSelectorState;
import jdk.jfr.Description;
import lombok.extern.slf4j.Slf4j;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static org.testng.Assert.*;
import static org.testng.Assert.assertEquals;


@Slf4j
public class NPractical {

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
                .setSlowMo(1000));
        context = browser.newContext();
        page = context.newPage();
    }

    @AfterMethod
    public void tearDown() {
        if (page != null) page.close();
        if (context != null) context.close();
        if (browser != null) browser.close();
        if (pw != null) pw.close();
    }

    /**
     * 1.   load: https://freelance-learn-automation.vercel.app/login
     * login
     * verify page title to contain 'courses'
     * verify that course count on the page is >0
     * verify footer icons count >0
     * 2.   load: https://freelance-learn-automation.vercel.app/login
     * verify that the login page is the one
     * admin@email.com
     * admin@123
     * verify welcome message
     * signoff and verify that sign in page is present
     * 3.   load: https://freelance-learn-automation.vercel.app/login
     * verify 'new user'
     * click new user
     * create new user
     * verify 'Signup successfully' message
     * 4.   load: https://freelance-learn-automation.vercel.app/login
     * login with
     * admin@email.com
     * admin@123
     * create new course
     * verify proper course created
     * delete the course
     * verify deleted
     * 5.   load: https://freelance-learn-automation.vercel.app/login
     * login with
     * admin@email.com
     * admin@123
     * click manage categories
     * switch to a new tab
     * Add new category
     * handle js allert -> create new item
     * click update
     * wait for 5 sec
     * update
     * verify updated
     * delete and verify deleted
     */

     /** <p>
     * Rules
     * Beginners Level
     * 1- Add assertion to your test
     * 2- Try to avoid Thread.sleep
     * 3- Submit as a github repository
     * 4- Add readme file
     * <p>
     * Advance Level
     * <p>
     * 1- Build Framework
     * 2- Use Design Pattern
     * 3- Create maven build
     * 4- Execute with mvn test
     * 5- Generate extent or allure report
     * 6- Submit as a github repository
     * 7- Add readme file
     */


    @Test
    @Description("load: https://freelance-learn-automation.vercel.app/login\n" +
            "     * login one_click123@mail.com passwordOneClick" +
            "     * verify page title to contain 'courses'\n" +
            "     * verify that course count on the page is >0\n" +
            "     * verify footer icons count >0")
    public void verifyCoursePageBasicTest() {

        page.navigate("https://freelance-learn-automation.vercel.app/login");
        page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Enter Email")).fill("one_click123@mail.com");
        page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Enter Password")).fill("passwordOneClick");
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Sign in")).click();

        String pageTitle = page.title();

        assertTrue(pageTitle.contains("Courses"));

        Locator allCourseCards = page.locator("div.course-card.row");
        allCourseCards.first().waitFor();
        assertTrue(allCourseCards.count() >= 1, "Course Card count is: " + allCourseCards.count());
        log.info("count is: {}", allCourseCards.count());

        Locator allSocialBtns = page.locator("div.social-btns").locator("a");
        allSocialBtns.first().waitFor();
        assertTrue(allSocialBtns.count() >= 1, "Social Buttons count is: " + allCourseCards.count());
        log.info("count is: {}", allSocialBtns.count());
    }

    @Test
    @Description("load: https://freelance-learn-automation.vercel.app/login\n" +
            "     verify that the login page is the one\n" +
            "     admin@email.com\n" +
            "     admin@123\n" +
            "     verify welcome message\n" +
            "     signoff and verify that sign in page is present")
    public void verifyWelcomeMsgAndSignOut() {
        String welcomeMsg = "Welcome Admin Manager to Learn Automation Courses";
        log.info("Expected welcome message is: {}", welcomeMsg);

        page.navigate("https://freelance-learn-automation.vercel.app/login");
        page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Enter Email")).fill("admin@email.com");
        page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Enter Password")).fill("admin@123");
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Sign in")).click();

        String welcomeMessage = page.locator("h4[class='welcomeMessage']").innerText();
        assertEquals(welcomeMessage, welcomeMsg);
        log.info("Actual welcome message is: {}", welcomeMessage);

        page.getByRole(AriaRole.IMG, new Page.GetByRoleOptions().setName("menu")).click();
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Sign out")).click();

        // verifying that on a login page
        assert page.url().contains("/login");
        page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName("Sign In")).waitFor();
    }

    @Test
    @Description("load: https://freelance-learn-automation.vercel.app/login\n" +
            "     * verify 'new user'\n" +
            "     * click new user\n" +
            "     * create new user\n" +
            "     * verify 'Signup successfully' message")
    public void verifyNewUserRegFlow() {
        long timestamp = System.currentTimeMillis();
        page.navigate("https://freelance-learn-automation.vercel.app/login");
        // verifying presence of "New user? Signup" on page in one line
        page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("New user? Signup")).waitFor();
        // verifying presence of "New user? Signup" on page by verifying text using assert
        String signupText = page.locator("a[href='/signup']").innerText();
        log.info("Signup element's text: {}", signupText);
        assertEquals(signupText, "New user? Signup", "Expected: New user? Signup, actual: " + signupText);

        page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("New user? Signup")).click();
        page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName("Sign Up")).waitFor();
        page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Name"))
                .fill("Practical Test" + timestamp);
        page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Email"))
                .fill("practical" + timestamp + "@mail.com");
        page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Password"))
                .fill("practicalTest" + timestamp);
        if (!page.getByRole(AriaRole.CHECKBOX, new Page.GetByRoleOptions().setName("Playwright")).isChecked()) {
            page.getByRole(AriaRole.CHECKBOX, new Page.GetByRoleOptions().setName("Playwright")).click();
        }
        page.locator("#state").selectOption("Bihar");
        page.locator("#hobbies").selectOption("Playing");
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Sign up")).click();

        assertThat(page.getByText("Signup successfully, Please login!")).isVisible();
    }

    @Test
    @Description("load: https://freelance-learn-automation.vercel.app/login\n" +
            "     * login with\n" +
            "     * admin@email.com\n" +
            "     * admin@123\n" +
            "     * create new course\n" +
            "     * verify proper course created\n" +
            "     * delete the course\n" +
            "     * verify deleted" +
            "!!! Add/remove")
    public void verifyCreateNewCourseFlow() throws IOException {

        page.navigate("https://freelance-learn-automation.vercel.app/login");
        page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Enter Email")).fill("admin@email.com");
        page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Enter Password")).fill("admin@123");
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Sign in")).click();

        page.getByText("Manage", new Page.GetByTextOptions().setExact(true)).hover();
        page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Manage Courses")).click();

        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Add New Course")).click();

        Locator fileInput = page.locator("input[type='file']");

        Path projectDocx = Paths.get(System.getProperty("user.dir"), "files", "test.docx");

        page.onceDialog(dialog -> {
            String message = dialog.message();
            log.info("Project docx alert: {}", dialog.message());
            Assert.assertEquals(message, "File should be of PNG or JPEG format");
            dialog.accept();
        });

        fileInput.setInputFiles(projectDocx.toAbsolutePath());
        log.info("After project docx upload: {}", fileInput.inputValue());

        if (fileInput.inputValue().isEmpty()) {
            log.info("No file chosen");
        }

        fileInput.setInputFiles(Paths
                .get("C:", "Users", "qamauto", "Documents", "keith-misner-h0Vxgz5tyXA-unsplash.jpg"));

        if (!fileInput.inputValue().isEmpty()) {
            log.info("File selected: {}", fileInput.inputValue());
        }

        page.locator("#name").fill("2New Course");
        page.locator("#description").fill("2dummy course");
        page.locator("#instructorNameId").fill("2Dummy");
        page.locator("#price").fill("1");
        page.locator("[name='startDate']").click();
        page.getByRole(AriaRole.OPTION,
                        new Page.GetByRoleOptions()
                                .setName("Choose Saturday, May 30th, 2026"))
                .click();
        page.locator("[name='endDate']").click();
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Next Month")).click();
        page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName("Choose Saturday, July 25th, 2026")).click();

        if (!page.locator("#isPermanent:visible").isChecked()) {
            page.locator("#isPermanent:visible").click();
        }

        page.getByText("Select Category", new Page.GetByTextOptions().setExact(true)).click();
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Playwright")).click();
//        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Save")).click(); // since the course cannot be deleted
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Cancel")).click();

        Locator courseRow = page.locator("tr")
                .filter(new Locator.FilterOptions()
                        .setHas(page.getByRole(AriaRole.CELL,
                                new Page.GetByRoleOptions()
                                        .setName("New Course")
                                        .setExact(true))));
        courseRow.waitFor();
        assertTrue(courseRow.isVisible());
        assertTrue(courseRow.locator("//td[contains(., 'Dummy')]/preceding-sibling::td//span").innerText().contains("1"));

        assertTrue(courseRow.getByText("Dummy", new Locator.GetByTextOptions().setExact(true)).isVisible());
        assertTrue(courseRow.getByText("Playwright", new Locator.GetByTextOptions().setExact(true)).isVisible());

        Locator thumbnail = courseRow.locator("img[alt='thumbnail']");
        thumbnail.waitFor(new Locator.WaitForOptions()
                .setState(WaitForSelectorState.VISIBLE));

        assertTrue(thumbnail.isVisible() && !thumbnail.getAttribute("src").isEmpty());
    }

    @Test
    @Description("load: https://freelance-learn-automation.vercel.app/login\n" +
            "     * login with\n" +
            "     * admin@email.com\n" +
            "     * admin@123\n" +
            "     * click manage categories\n" +
            "     * switch to a new tab\n" +
            "     * Add new category\n" +
            "     * handle js allert -> create new item\n" +
            "     * click update\n" +
            "     * wait for 5 sec\n" +
            "     * update\n" +
            "     * verify updated\n" +
            "     * delete and verify deleted")
    public void verifyCreateDeleteCategoryFlow(){
        String categoryName = "Dummy";
        page.navigate("https://freelance-learn-automation.vercel.app/login");
        page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Enter Email")).fill("admin@email.com");
        page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Enter Password")).fill("admin@123");
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Sign in")).click();

        page.getByText("Manage", new Page.GetByTextOptions().setExact(true)).hover();
        page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Manage Categories")).click();

        Page manageCatPage = context.waitForPage(()->{
            page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Manage Categories")).click();
        });

        manageCatPage.onceDialog(dialog -> {
            String message = dialog.message();
            log.info("Create Category Alert's message: {}", message);
            Assert.assertEquals(message, "Enter a Category Name");
            dialog.accept(categoryName);
        });

        manageCatPage.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Add New Category")).click();
        manageCatPage.waitForTimeout(5000);
        assertTrue(manageCatPage.getByText("Dummy", new Page.GetByTextOptions().setExact(true)).isVisible());

        manageCatPage.onceDialog(dialog -> {
            String message = dialog.message();
            log.info("Update Category Alert's message: {}", message);
            Assert.assertEquals(message, "Update the category");
            dialog.accept(categoryName + "UPD");
        });
        manageCatPage.locator("//tr[td[contains(., 'Dummy')]]//td[3]//button").click();
        manageCatPage.getByText("DummyUPD", new Page.GetByTextOptions().setExact(true)).waitFor();

        manageCatPage.locator("//tr[td[contains(., 'DummyUPD')]]//td[2]//button").click();
        manageCatPage.getByText("Delete Category", new Page.GetByTextOptions().setExact(true)).waitFor();
        assertTrue(manageCatPage.getByText("Are you sure that you want to delete this category?", new Page.GetByTextOptions().setExact(true)).isVisible());

        manageCatPage.locator("div.modal-footer").locator("button").nth(1).click();
        manageCatPage.waitForTimeout(1000);

        assertEquals(manageCatPage.getByText("DummyUPD", new Page.GetByTextOptions().setExact(true)).count(), 0);
    }


}
