package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import lombok.extern.slf4j.Slf4j;
import org.testng.Assert;

import java.nio.file.Path;

@Slf4j
public class FreelanceLearnAutomationManageCoursesPage {

    private final Page page;

    public FreelanceLearnAutomationManageCoursesPage(Page page) {
        this.page = page;
    }

    private Locator manageMenuSection() {
        return page.getByText("Manage", new Page.GetByTextOptions().setExact(true));
    }

    private Locator manageCoursesOption() {
        return page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Manage Courses"));
    }

    private Locator addNewCourseBtn() {
        return page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Add New Course"));
    }

    private Locator fileInput() {
        return page.locator("input[type='file']");
    }

    public Locator courseRow() {
        return page.locator("tr").filter(new Locator.FilterOptions()
                .setHas(page.getByRole(AriaRole.CELL,
                        new Page.GetByRoleOptions()
                                .setName("New Course")
                                .setExact(true))));
    }

    public String priceInnerText() {
        return courseRow().locator("//td[contains(., 'Dummy')]/preceding-sibling::td//span").innerText();
    }

    public Locator thumbnail() {
        return courseRow().locator("img[alt='thumbnail']");
    }

    public Locator instructorName(String instructorName) {
        return courseRow().getByText(instructorName, new Locator.GetByTextOptions().setExact(true));
    }

    public void enterManageCoursesPage() {
        manageMenuSection().hover();
        manageCoursesOption().click();
    }

    public void openAddNewCourseModal() {
        addNewCourseBtn().click();
    }

    public void verifyInvalidThumbnailRejected(Path toFile) {
        page.onceDialog(dialog -> {
            String message = dialog.message();
            log.info("Project docx alert: {}", dialog.message());
            Assert.assertEquals(message, "File should be of PNG or JPEG format");
            dialog.accept();
        });

        fileInput().setInputFiles(toFile.toAbsolutePath());
        log.info("After project docx upload: {}", fileInput().inputValue());
        if (fileInput().inputValue().isEmpty()) {
            log.info("No file chosen");
        }
    }

    public void uploadValidThumbnail(Path toFile) {
        fileInput().setInputFiles(toFile.toAbsolutePath());
        if (!fileInput().inputValue().isEmpty()) {
            log.info("File selected: {}", fileInput().inputValue());
        }
    }

    public void fillCourseDetails(
            String courseName,
            String courseDescription,
            String instructorName,
            String price,
            String setStartDate,
            String setEndDate,
            boolean isPermanent,
            String setCategory) {
        page.locator("#name").fill(courseName);
        page.locator("#description").fill(courseDescription);
        page.locator("#instructorNameId").fill(instructorName);
        page.locator("#price").fill(price);
        page.locator("[name='startDate']").click();
        page.getByRole(AriaRole.OPTION,
                new Page.GetByRoleOptions()
                        .setName(setStartDate)).click();
        page.locator("[name='endDate']").click();
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Next Month")).click();
        page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName(setEndDate)).click();

        if (isPermanent) {
            if (!page.locator("#isPermanent:visible").isChecked()) {
                page.locator("#isPermanent:visible").click();
            }
        }

        page.getByText("Select Category", new Page.GetByTextOptions().setExact(true)).click();
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(setCategory)).click();
    }

    public void saveCourse() {
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Save")).click();
    }

    public void cancelCourseCreation() {
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Cancel")).click();
    }
}
