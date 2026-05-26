import com.microsoft.playwright.*;
import com.microsoft.playwright.assertions.PlaywrightAssertions;
import lombok.extern.slf4j.Slf4j;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

@SuppressWarnings({"MarkdownDocumentationCommentsMigration", "DanglingJavadoc"})
@Slf4j
public class EAutoWaitAndActionabilityCheckTest {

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
    public void debugWithPWTools() {

        String expectedPageTitle = "Learn Automation Courses";

        page.navigate("https://freelance-learn-automation.vercel.app/login");

        String pageTitle = page.title();
        log.info("Page title is {}", pageTitle);
        PlaywrightAssertions.assertThat(page).hasTitle(expectedPageTitle);

        /**
         * use pause() to activate inspector
         * to skip non-essential actionability checks and perform the click anyway - pass as an argument to click():
         *     new Locator.ClickOptions().setForce(true)
         */
        page.pause();

        page.getByText("New user? Signup").click(new Locator.ClickOptions().setForce(true));

        Locator signUpBtn = page.locator("xpath=//button[@type='submit']");
        PlaywrightAssertions.assertThat(signUpBtn).isDisabled();

        page.locator("#name").fill("Name");
        page.locator("#email").fill("name_"+System.currentTimeMillis()+"@email.com");
        page.locator("#password").fill("password");

        Locator checkboxSelenium = page.locator("//label[text()='Selenium']//preceding::input[1]");
//        PlaywrightAssertions.assertThat(checkboxSelenium).isChecked();
        if(!checkboxSelenium.isChecked()) {
            checkboxSelenium.click();
        }
        PlaywrightAssertions.assertThat(checkboxSelenium).isChecked();

        Locator checkboxPlaywright = page.locator("//label[text()='Playwright']//preceding::input[1]");
        if(!checkboxPlaywright.isChecked()) {
            checkboxPlaywright.click();
        }
        PlaywrightAssertions.assertThat(checkboxPlaywright).isChecked();

        /** RADIO BTN */
        if(!page.locator("//input[@value='Male']").isChecked()){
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

    }


    /**
     Here is the complete list of actionability checks performed for each action:

     Action	                Visible Stable	Receives Events	Enabled	Editable
     locator.check()	    Yes	    Yes	    Yes	            Yes	    -
     locator.click()	    Yes	    Yes	    Yes	            Yes	    -
     locator.dblclick()	    Yes	    Yes	    Yes	            Yes	    -
     locator.setChecked()	Yes	    Yes	    Yes	            Yes	    -
     locator.tap()	        Yes	    Yes	    Yes	            Yes     -
     locator.uncheck()	    Yes	    Yes	    Yes	            Yes	    -
     locator.hover()	    Yes	    Yes	    Yes	            -	    -
     locator.dragTo()	    Yes	    Yes	    Yes	            -	    -
     locator.screenshot()	Yes	    Yes	    -	            -	    -
     locator.fill()	        Yes	    -	    -	            Yes	    Yes
     locator.clear()	    Yes	    -	    -	            Yes	    Yes
     locator.selectOption()	Yes	    -	    -	            Yes	    -
     locator.selectText()	Yes	    -	    -	            -	    -
     locator.scrollIntoViewIfNeeded()
                            -	    Yes	    -	            -	    -
     locator.blur()	        -	    -	    -	            -	    -
     locator.dispatchEvent()-	    -	    -	            -	    -
     locator.focus()	    -	    -	    -	            -	    -
     locator.press()	    -	    -	    -	            -	    -
     locator.pressSequentially()
                            -	    -	    -	            -	    -
     locator.setInputFiles()-	    -	    -	            -	    -

     ____________________________________________________________________
     Assertions
     Playwright includes auto-retrying assertions that remove flakiness by waiting until the condition is met, similarly to auto-waiting before actions.

     Assertion	Description
     expect(locator).toBeAttached()	Element is attached
     expect(locator).toBeChecked()	Checkbox is checked
     expect(locator).toBeDisabled()	Element is disabled
     expect(locator).toBeEditable()	Element is editable
     expect(locator).toBeEmpty()	Container is empty
     expect(locator).toBeEnabled()	Element is enabled
     expect(locator).toBeFocused()	Element is focused
     expect(locator).toBeHidden()	Element is not visible
     expect(locator).toBeInViewport()	Element intersects viewport
     expect(locator).toBeVisible()	Element is visible
     expect(locator).toContainText()	Element contains text
     expect(locator).toHaveAttribute()	Element has a DOM attribute
     expect(locator).toHaveClass()	Element has a class property
     expect(locator).toHaveCount()	List has exact number of children
     expect(locator).toHaveCSS()	Element has CSS property
     expect(locator).toHaveId()	Element has an ID
     expect(locator).toHaveJSProperty()	Element has a JavaScript property
     expect(locator).toHaveText()	Element matches text
     expect(locator).toHaveValue()	Input has a value
     expect(locator).toHaveValues()	Select has options selected
     expect(page).toHaveTitle()	Page has a title
     expect(page).toHaveURL()	Page has a URL
     expect(response).toBeOK()	Response has an OK status


     */
}
