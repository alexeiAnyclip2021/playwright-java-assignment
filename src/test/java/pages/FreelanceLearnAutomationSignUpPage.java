package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;


public class FreelanceLearnAutomationSignUpPage {

    private final Page page;
    long timestamp = System.currentTimeMillis();


    public FreelanceLearnAutomationSignUpPage(Page page) {
        this.page = page;
    }

    private Locator nameField(){
        return page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Name"));
    }

    private Locator emailField(){
        return page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Email"));
    }

    private Locator passwordField() {
        return page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Password"));
    }

    private Locator checkbox(String checkboxSelection){
        return page.getByRole(AriaRole.CHECKBOX, new Page.GetByRoleOptions().setName(checkboxSelection));
    }

    private Locator dropdownElement(){
        return page.locator("#state");
    }

    private Locator multiChoiceSection(){
        return page.locator("#hobbies");
    }

    private Locator signUpBtn(){
        return page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Sign up"));
    }

    public void fillInAllAndSignUp(
            String name,
            String emailPreAt,
            String emailAtAndFurther,
            String password,
            String checkboxSelection,
            String dropdownSelection,
            String multiChoiceSelection){
        nameField().fill(name+timestamp);
        emailField().fill(emailPreAt+timestamp+emailAtAndFurther);
        passwordField().fill(password+timestamp);
        if(!checkbox(checkboxSelection).isChecked()){
            checkbox(checkboxSelection).click();
        }
        dropdownElement().selectOption(dropdownSelection);
        multiChoiceSection().selectOption(multiChoiceSelection);
        signUpBtn().click();
    }
}
