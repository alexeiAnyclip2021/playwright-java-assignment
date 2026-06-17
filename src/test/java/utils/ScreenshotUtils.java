package utils;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ScreenshotUtils {

    static SimpleDateFormat customFormat = new SimpleDateFormat("dd_MM_yy_HH_mm_ss");

    private static String getTimeStamp() {
        return customFormat.format(new Date());
    }

    public static byte[] captureScreenShot(Page page, boolean fullPage) {

        String newDate = getTimeStamp();
        byte[] arr = page.screenshot(new Page.ScreenshotOptions()
                .setFullPage(fullPage)
                .setPath(Paths.get("screenshots/" + newDate + ".png")));

        return arr;
    }

    public static byte[] captureScreenShot(Page page, boolean fullPage, String getClassName) {

        String newDate = getTimeStamp();
        byte[] arr = page.screenshot(new Page.ScreenshotOptions()
                .setFullPage(fullPage)
                .setPath(Paths.get("screenshots/" + getClassName + "_" + newDate + ".png")));

        return arr;
    }

    public static void captureElementShot(
            String testClassName,
            String elementName,
            Locator locator) {

        String newDate = getTimeStamp();

        locator.screenshot(new Locator.ScreenshotOptions()
                .setPath(Paths.get("screenshots/" + testClassName + "_" + elementName + "_" + newDate + ".png")));
    }
}
