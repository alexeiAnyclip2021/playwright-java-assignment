import com.microsoft.playwright.*;
import com.microsoft.playwright.options.WaitForSelectorState;
import lombok.extern.slf4j.Slf4j;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import static org.testng.Assert.*;


@SuppressWarnings("DanglingJavadoc")
@Slf4j
public class BFirstTestNGBaseTest {

    Playwright pw;
    Browser browser;
    Page page;

    @BeforeMethod
    public void setUp() {
        pw = Playwright.create();
        browser = pw.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setChannel("chrome"));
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
        String expectedPageTitle = "Transform Your Business with AI-Powered Video Solutions";

        page.navigate("https://anyclip.com/");

        /**
         * Verifying page title
         */
        String pageTitle = page.title();
        log.info("Page title is {}", pageTitle);
//        PlaywrightAssertions.assertThat(page).hasTitle(expectedPageTitle);
        assertEquals(page.title(), expectedPageTitle);

        /**
         * moving to Contact Us page by click; various locator methods
         */
        Locator menu = page.locator("ul.buttons.sf-menu");
        menu.locator("span.menu-title-text")
                .filter(new Locator.FilterOptions().setHasText("Contact Us"))
                .click();

        /**
         * Accessing current page header and verifying the text using PlaywrightAssertions and java assert (for now while in main)
         */
        Locator contactPageHeader = page.locator("css=h1[data-inquiry='talk to us']");
//        log.info("Contact page header's inner text is {}", contactPageHeader.innerText());
        String contactPageHeaderText1 = contactPageHeader.textContent();
        String contactPageHeaderText3 = contactPageHeader.innerText();

//        PlaywrightAssertions.assertThat(contactPageHeader).hasText("Talk to Us");
        log.info("Contact page header text content is {}", contactPageHeaderText1);
        assertEquals(contactPageHeader.textContent(), "Talk to Us");

//        String contactPageHeaderText2 = contactPageHeader.toString();
//        PlaywrightAssertions.assertThat(contactPageHeader).containsText("Talk to");
//        log.info("Contact page header to String is {}", contactPageHeaderText2);
//        assertTrue(contactPageHeader.toString().contains("talk to"));

//        assert contactPageHeader.innerText().equals("TALK TO US");
        log.info("Contact page header inner text is {}", contactPageHeaderText1);
        assertEquals(contactPageHeader.innerText(), "TALK TO US");

        /**
         * accessing elements inside the iFrame and interacting with them
         */
        FrameLocator form = page.frameLocator("iframe#hs-form-iframe-0");
        Locator firstNameInput = form.locator("input[id^='firstname-']");
        firstNameInput.fill("firstname");

        page.waitForTimeout(1000);
        form.locator("xpath=//input[@type='submit']").click();
        page.waitForTimeout(1000);

        /**
         * After unsuccessfull submit acton moving back to the Home page and verifying the URL
         */

//        Locator logo = page.locator("#top #logo").first(); // .last() or (.nth() where index is arg)
        Locator logo = page.locator("#top a#logo:visible");
        logo.waitFor(new Locator.WaitForOptions()
                .setState(WaitForSelectorState.VISIBLE));
        logo.click();

//        PlaywrightAssertions.assertThat(page).hasURL(Pattern.compile("anyclip.com"));
        assertTrue(page.url().contains("anyclip.com"));
//        PlaywrightAssertions.assertThat(page).hasURL("https://anyclip.com/");
        assertEquals(page.url(), "https://anyclip.com/");
    }
}
