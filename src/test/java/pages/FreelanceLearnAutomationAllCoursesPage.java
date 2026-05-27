package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class FreelanceLearnAutomationAllCoursesPage {

    private final Page page;


    public FreelanceLearnAutomationAllCoursesPage(Page page) {
        this.page = page;
    }

    public Locator welcomeMsg(){
        return page.locator("h4[class='welcomeMessage']");
    }

    private Locator menuBtn(){
        return page.getByRole(AriaRole.IMG, new Page.GetByRoleOptions().setName("menu"));
    }

    private Locator signOutBtn(){
        return page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Sign out"));
    }

    public Locator allCourseCards(){
        return page.locator("div.course-card.row");
    }

    public Locator allSocialBtns(){
        return page.locator("div.social-btns").locator("a");
    }

    public void signOut(){
        menuBtn().click();
        signOutBtn().click();
    }
}
