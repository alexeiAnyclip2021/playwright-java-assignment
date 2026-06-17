package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class FreelanceLearnAutomationLoginPage {

    private final Page page;

    public FreelanceLearnAutomationLoginPage(Page page) {
        this.page = page;
    }

    public Page getPage() {
        return page;
    }

    private Locator emailField() {
        return page.getByRole(AriaRole.TEXTBOX,
                new Page.GetByRoleOptions().setName("Enter Email")); //.fill("one_click123@mail.com");
    }

    public Locator getEmailField(){
        return emailField();
    }

    private Locator passwordField() {
        return page.getByRole(AriaRole.TEXTBOX,
                new Page.GetByRoleOptions().setName("Enter Password")); //.fill("passwordOneClick");
    }

    public Locator getPasswordField(){
        return passwordField();
    }

    private Locator signInBtn() {
        return page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Sign in"));
    }

    private Locator newUserSignUpBtn(){
        return page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("New user? Signup"));
    }

    public Locator loginContainer(){
        return page.locator("#login_container");
    }

    public Locator getSocialLinks(){
        return loginContainer().locator("//div[@class='social-btns'] //a");
    }

    public void verifyOnSignInPage(){
        page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName("Sign In")).waitFor();
    }

    public void login(String email, String password) {
        emailField().fill(email);
        passwordField().fill(password);
        signInBtn().click();
    }

    public void open(){
        page.navigate("https://freelance-learn-automation.vercel.app/login");
    }

    public void verifyNewUserSignUpTextElementPresent(){
        // verifying presence of "New user? Signup" on page in one line
        page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("New user? Signup")).waitFor();
    }

    public String signUpElementText(){
        String signupText = page.locator("a[href='/signup']").innerText();
        log.info("Signup element's text: {}", signupText);
        return signupText;
    }

    public void clickSignUpBtn(){
        newUserSignUpBtn().click();
    }
}
