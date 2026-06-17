import base.TestBase;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.FreelanceLearnAutomationLoginPage;

public class SKeyboardHandlingTest extends TestBase {

    FreelanceLearnAutomationLoginPage loginPage;

    @BeforeMethod
    public void setUp() {
        setUp("chrome", false, 500);
        loginPage = new FreelanceLearnAutomationLoginPage(page);
    }

    @Test
    public void test() {
        loginPage.open();

        loginPage.verifyOnSignInPage();

        loginPage.getEmailField().fill("abc@mail.com");
//         loginPage.login("abc@mail.com","a");

        loginPage.getPage().keyboard().down("Control");
        loginPage.getPage().keyboard().press("A");
        loginPage.getPage().keyboard().press("C");
        loginPage.getPage().keyboard().up("Control");

        loginPage.getPasswordField().click();
        loginPage.getPage().keyboard().down("Control");
        loginPage.getPage().keyboard().press("V");
        loginPage.getPage().keyboard().up("Control");

        loginPage.getPage().keyboard().press("Enter");

        page.waitForTimeout(1);
    }

}
