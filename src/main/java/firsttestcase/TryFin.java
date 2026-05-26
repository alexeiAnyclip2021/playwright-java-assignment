package firsttestcase;

import com.microsoft.playwright.*;
import com.microsoft.playwright.assertions.PlaywrightAssertions;
import com.microsoft.playwright.options.WaitForSelectorState;
import gettingstarted.DiffBrowsers;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.regex.Pattern;


public class TryFin {
    private static final Logger log = LoggerFactory.getLogger(DiffBrowsers.class);

    public static void main(String[] args) {

        String expectedPageTitle = "Transform Your Business with AI-Powered Video Solutions";

        Playwright pw = Playwright.create();
        Browser browser = null;
        Page page = null;

        try {
            /** Launch shortcut             */
            browser = pw.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setChannel("chrome"));
            page = browser.newPage();
            page.navigate("https://anyclip.com/");

            /**
             * Verifying page title
             */
            String pageTitle = page.title();
            log.info("Page title is {}", pageTitle);
            PlaywrightAssertions.assertThat(page).hasTitle(expectedPageTitle);

            /**
             * moving to Contact Us page by click; various locator methods
             */
            page.waitForTimeout(3000);
//            page.locator("#menu-item-3850").click(); // # is for id (of the upper element (unique) in this particular case); # requires exact match
//            page.locator("xpath=//span[contains(@class,'menu-title-text') and normalize-space()='Contact Us']").click(); // xpath flex by 'contain; or just //span[@class='menu-title-text' and normalize-space()='Contact Us']
//            page.locator("css=span[class='menu-title-text']").filter(new Locator.FilterOptions().setHasText("Contact Us")).click(); // by CSS
            Locator menu = page.locator("ul.buttons.sf-menu");
//            Locator menu = page.locator("css=ul[class='buttons sf-menu']");
//            menu.getByText("Contact Us").click();
            menu.locator("span.menu-title-text")
                    .filter(new Locator.FilterOptions().setHasText("Contact Us"))
                    .click();
            page.waitForTimeout(3000);

            /**
             * Accessing current page header and verifying the text using PlaywrightAssertions and java assert (for now while in main)
             */
            // <h1 class="anyclip-header--five mono weight-medium" style="text-align: center;" data-inquiry="talk to us">Talk to Us</h1>
            Locator contactPageHeader = page.locator("css=h1[data-inquiry='talk to us']");
            log.info("Contact page header is {}", contactPageHeader.innerText());
            PlaywrightAssertions.assertThat(contactPageHeader).hasText("Talk to Us");
            PlaywrightAssertions.assertThat(contactPageHeader).containsText("Talk to");
            assert contactPageHeader.innerText().equals("TALK TO US");

            /**
             * accessing elements inside the iFrame and interacting with them
             */
            FrameLocator form = page.frameLocator("iframe#hs-form-iframe-0");
            Locator firstNameInput = form.locator("input[id^='firstname-']");
//            firstNameInput.waitFor();
            firstNameInput.fill("firstname");

            page.waitForTimeout(1000);
            form.locator("xpath=//input[@type='submit']").click();
            page.waitForTimeout(1000);

            /**
             * After unsuccessfull submit acton moving back to the Home page and verifying the URL
             */

            Locator logo = page.locator("#top #logo").first(); // .last() or (.nth() where index is arg)
            logo.waitFor(new Locator.WaitForOptions()
                    .setState(WaitForSelectorState.VISIBLE));
            logo.click();

            PlaywrightAssertions.assertThat(page).hasURL(Pattern.compile("anyclip.com"));
            PlaywrightAssertions.assertThat(page).hasURL("https://anyclip.com/");


        } finally {
            if (page != null) page.close();
            if (browser != null) browser.close();
            if (pw != null) pw.close();
        }
    }
}
