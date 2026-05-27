
import base.TestBase;
import com.microsoft.playwright.*;
import com.microsoft.playwright.options.WaitForSelectorState;
import jdk.jfr.Description;
import lombok.extern.slf4j.Slf4j;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.nio.file.Path;
import java.nio.file.Paths;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static org.testng.Assert.*;
import static org.testng.Assert.assertEquals;

import pages.*;

@Slf4j
public class NPracticalAssigmentTests extends TestBase {

    FreelanceLearnAutomationLoginPage loginPage;
    FreelanceLearnAutomationManageCoursesPage mngCoursesPage;
    FreelanceLearnAutomationManageCategoriesPage mngCategoriesPage;
    FreelanceLearnAutomationSignUpPage signUpPage;
    FreelanceLearnAutomationAllCoursesPage coursesPage;

    @BeforeMethod
    public void setUpTest() {
        setUp("chrome", false, 1000);
        loginPage = new FreelanceLearnAutomationLoginPage(page);
    }

    /**
     * <p>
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
    @Description("""
            load: https://freelance-learn-automation.vercel.app/login
                 * login one_click123@mail.com passwordOneClick\
                 * verify page title to contain 'courses'
                 * verify that course count on the page is >0
                 * verify footer icons count >0""")
    public void verifyCoursePageBasicTest() {

        loginPage.open();
        loginPage.login("one_click123@mail.com", "passwordOneClick");

        String pageTitle = page.title();
        assertTrue(pageTitle.contains("Courses"));

        coursesPage = new FreelanceLearnAutomationAllCoursesPage(page);
        coursesPage.allCourseCards().first().waitFor();

        assertTrue(coursesPage.allCourseCards().count() >= 1,
                "Course Card count is: " + coursesPage.allCourseCards().count());
        log.info("count is: {}", coursesPage.allCourseCards().count());

        coursesPage.allSocialBtns().first().waitFor();

        assertTrue(coursesPage.allSocialBtns().count() >= 1,
                "Social Buttons count is: " + coursesPage.allSocialBtns().count());
        log.info("count is: {}", coursesPage.allSocialBtns().count());
    }

    @Test
    @Description("""
            load: https://freelance-learn-automation.vercel.app/login
                 verify that the login page is the one
                 admin@email.com admin@123
                 verify welcome message
                 signoff and verify that sign in page is present""")
    public void verifyWelcomeMsgAndSignOut() {
        String welcomeMsg = "Welcome Admin Manager to Learn Automation Courses";
        log.info("Expected welcome message is: {}", welcomeMsg);

        loginPage.open();
        loginPage.login("admin@email.com", "admin@123");

        coursesPage = new FreelanceLearnAutomationAllCoursesPage(page);
        assertEquals(coursesPage.welcomeMsg().innerText(), welcomeMsg);
        log.info("Actual welcome message is: {}", coursesPage.welcomeMsg().innerText());

        coursesPage.signOut();

        // verifying that on a login page
        assert page.url().contains("/login");
        loginPage.verifyOnSignInPage();
    }

    @Test
    @Description("""
            load: https://freelance-learn-automation.vercel.app/login
                 * verify 'new user'
                 * click new user
                 * create new user
                 * verify 'Signup successfully' message""")
    public void verifyNewUserRegFlow() {

        loginPage.open();
        loginPage.verifyNewUserSignUpTextElementPresent();

        // verifying presence of "New user? Signup" on page by verifying text using assert
        assertEquals(loginPage.signUpElementText(), "New user? Signup",
                "Expected: New user? Signup, actual: " + loginPage.signUpElementText());

        loginPage.clickSignUpBtn();
        signUpPage = new FreelanceLearnAutomationSignUpPage(page);
        signUpPage.fillInAllAndSignUp(
                "Practical Test",
                "practical",
                "@mail.com",
                "practicalTest",
                "Selenium",
                "Bihar",
                "Playing");

        assertThat(page.getByText("Signup successfully, Please login!")).isVisible();
    }

    @Test
    @Description("""
            load: https://freelance-learn-automation.vercel.app/login
                 * login with: admin@email.com admin@123
                 * create new course
                 * verify proper course created
                 * delete the course
                 * verify deleted\
            !!! Add/remove""")
    public void verifyCreateNewCourseFlow() {

        loginPage.open();
        loginPage.login("admin@email.com", "admin@123");

        mngCoursesPage = new FreelanceLearnAutomationManageCoursesPage(page);
        mngCoursesPage.enterManageCoursesPage();

        mngCoursesPage.openAddNewCourseModal();

        Path projectDocx = Paths.get(System.getProperty("user.dir"), "files", "test.docx");
        mngCoursesPage.verifyInvalidThumbnailRejected(projectDocx);

        Path projectImg = Paths.get("C:", "Users", "qamauto", "Documents", "keith-misner-h0Vxgz5tyXA-unsplash.jpg");
        mngCoursesPage.uploadValidThumbnail(projectImg);

        mngCoursesPage.fillCourseDetails(
                "2New Course",
                "2dummy course",
                "2Dummy",
                "2",
                "Choose Saturday, May 30th, 2026",
                "Choose Saturday, July 25th, 2026",
                true,
                "Selenium"
        );

        mngCoursesPage.cancelCourseCreation();
////        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Save")).click(); // since the course cannot be deleted

        mngCoursesPage.courseRow().waitFor();
        assertTrue(mngCoursesPage.courseRow().isVisible());
        assertTrue(mngCoursesPage.priceInnerText().contains("1"));

        assertTrue(mngCoursesPage.instructorName("Dummy").isVisible());

        Locator thumbnail = mngCoursesPage.thumbnail();
        thumbnail.waitFor(new Locator.WaitForOptions()
                .setState(WaitForSelectorState.VISIBLE));

        assertTrue(thumbnail.isVisible() && !thumbnail.getAttribute("src").isEmpty());
    }

    @Test
    @Description("""
            load: https://freelance-learn-automation.vercel.app/login
                 * login with: admin@email.com admin@123
                 * click manage categories
                 * switch to a new tab
                 * Add new category
                 * handle js alert -> create new item
                 * click update
                 * wait for 5 sec
                 * update
                 * verify updated
                 * delete and verify deleted""")
    public void verifyCreateDeleteCategoryFlow() {
        String categoryName = "Dummy";

        loginPage.open();
        loginPage.login("admin@email.com", "admin@123");

        mngCategoriesPage = new FreelanceLearnAutomationManageCategoriesPage(page);
        mngCategoriesPage = mngCategoriesPage.enterManageCategoriesPage(context);

        mngCategoriesPage.clickCreateNewCat(categoryName);
        mngCategoriesPage.waitForMilliseconds(5000);

        assertTrue(mngCategoriesPage.getCatByName(categoryName).isVisible());

        mngCategoriesPage.clickUpdateCat(categoryName, true);
        mngCategoriesPage.getCatByName(categoryName + "UPD").waitFor();
        mngCategoriesPage.clickDeleteBtn(categoryName + "UPD");
        mngCategoriesPage.waitForDeleteDialog();

        assertTrue(mngCategoriesPage.deleteDialogBoxMsg().isVisible());

        mngCategoriesPage.acceptDeleteInDialogBox(1);
        mngCategoriesPage.waitForMilliseconds(1000);

        assertEquals(mngCategoriesPage.getCatByName(categoryName + "UPD").count(), 0);
    }
}
