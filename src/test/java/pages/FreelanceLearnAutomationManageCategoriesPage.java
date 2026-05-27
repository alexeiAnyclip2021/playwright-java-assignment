package pages;

import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import lombok.extern.slf4j.Slf4j;
import org.testng.Assert;

@Slf4j
public class FreelanceLearnAutomationManageCategoriesPage {

    private final Page page;


    public FreelanceLearnAutomationManageCategoriesPage(Page page) {
        this.page = page;
    }

    private Locator manageMenuSection() {
        return page.getByText("Manage", new Page.GetByTextOptions().setExact(true));
    }

    private Locator manageCategoriesOption() {
        return page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Manage Categories"));
    }

    private Locator addNewCatBtn() {
        return page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Add New Category"));
    }

    public Locator getCatByName(String catName) {
        return page.getByText(catName, new Page.GetByTextOptions().setExact(true));
    }

    private Locator deleteBtn(String catName) {
        return page.locator("//tr[td[contains(., '" + catName + "')]]//td[2]//button");
    }

    public void clickDeleteBtn(String catName) {
        deleteBtn(catName).click();
    }

    public void waitForDeleteDialog() {
        page.getByText("Delete Category", new Page.GetByTextOptions().setExact(true)).waitFor();
    }

    public Locator deleteDialogBoxMsg() {
        return page.getByText(
                "Are you sure that you want to delete this category?",
                new Page.GetByTextOptions().setExact(true));
    }

    public void acceptDeleteInDialogBox(int index) {
        page.locator("div.modal-footer").locator("button").nth(index).click();
    }

    public void clickCreateNewCat(String categoryName) {
        page.onceDialog(dialog -> {
            String message = dialog.message();
            log.info("Create Category Alert's message: {}", message);
            Assert.assertEquals(message, "Enter a Category Name");
            dialog.accept(categoryName);
        });

        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Add New Category")).click();
    }

    public void clickUpdateCat(String categoryName, boolean ifUPD) {
        page.onceDialog(dialog -> {
            String message = dialog.message();
            log.info("Update Category Alert's message: {}", message);
            Assert.assertEquals(message, "Update the category");
            if (ifUPD) {
                dialog.accept(categoryName + "UPD");
            } else {
                dialog.accept(categoryName);
            }
        });
        page.locator("//tr[td[contains(., '" + categoryName + "')]]//td[3]//button").click();
    }

    public FreelanceLearnAutomationManageCategoriesPage enterManageCategoriesPage(BrowserContext context) {
        manageMenuSection().hover();
        Page manageCatPage = context.waitForPage(() -> {
            manageCategoriesOption().click();
        });
        return new FreelanceLearnAutomationManageCategoriesPage(manageCatPage);
    }

    public void waitForMilliseconds(int milliseconds) {
        page.waitForTimeout(milliseconds);
    }
}
