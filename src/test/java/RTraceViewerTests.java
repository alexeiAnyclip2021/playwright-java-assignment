import base.TestBase;
import com.microsoft.playwright.Tracing;
import jdk.jfr.Description;
import lombok.extern.slf4j.Slf4j;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.FreelanceLearnAutomationAllCoursesPage;
import pages.FreelanceLearnAutomationLoginPage;

import java.nio.file.Paths;

import static org.testng.Assert.assertEquals;

@SuppressWarnings("DanglingJavadoc")
@Slf4j
public class RTraceViewerTests extends TestBase {

    FreelanceLearnAutomationLoginPage loginPage;
    FreelanceLearnAutomationAllCoursesPage coursesPage;


    @BeforeMethod
    public void setUp() {
        setUp("chrome", false, 500, new Tracing.StartOptions()
                .setSources(true)
                .setSnapshots(true)
                .setScreenshots(true)
        );
        loginPage = new FreelanceLearnAutomationLoginPage(page);
    }

    @AfterMethod
    @Override
    public void tearDown() {
        context.tracing().stop(new Tracing.StopOptions()
                .setPath(Paths.get("traces/trace.zip")));
        super.tearDown();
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

    /**
     * 2 ways to view the trace
     * 1. https://trace.playwright.dev/ drop from playwright/traces folder
     * 2. mvn exec:java "-Dexec.mainClass=com.microsoft.playwright.CLI" "-Dexec.args=show-trace traces/trace.zip" while in project folder in IDEA terminal
     */

}
