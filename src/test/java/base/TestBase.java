package base;

import com.microsoft.playwright.*;
import org.testng.annotations.AfterMethod;

import java.util.Arrays;

public class TestBase {

    protected Playwright pw;
    protected Browser browser;
    protected BrowserContext context;
    protected Page page;

    public void setUp(String channel, boolean setHeadless, int setSlowMo) {
        pw = Playwright.create();
        browser = pw.chromium().launch(new BrowserType.LaunchOptions()
                .setChannel(channel)
                .setHeadless(setHeadless)
                .setSlowMo(setSlowMo));
        context = browser.newContext();
        page = context.newPage();
    }

    public void setUp(String channel, boolean setHeadless, int setSlowMo, Browser.NewContextOptions options) {
        pw = Playwright.create();
        browser = pw.chromium().launch(new BrowserType.LaunchOptions()
                .setChannel(channel)
                .setHeadless(setHeadless)
                .setSlowMo(setSlowMo));
        context = browser.newContext(options);
        page = context.newPage();
    }

    public void setUp(String channel, boolean setHeadless, int setSlowMo, String arguments) {
        pw = Playwright.create();
        browser = pw.chromium().launch(new BrowserType.LaunchOptions()
                .setChannel(channel)
                .setHeadless(setHeadless)
                .setSlowMo(setSlowMo)
                .setArgs(Arrays.asList(arguments)));
        context = browser.newContext(new Browser.NewContextOptions()
                .setViewportSize(null));
        page = context.newPage();
    }

    public void setUp(String channel,
                      boolean headless,
                      int slowMo,
                      Tracing.StartOptions tracingOptions) {

        pw = Playwright.create();

        browser = pw.chromium().launch(new BrowserType.LaunchOptions()
                .setChannel(channel)
                .setHeadless(headless)
                .setSlowMo(slowMo));

        context = browser.newContext();

        if (tracingOptions != null) {
            context.tracing().start(tracingOptions);
        }

        page = context.newPage();
    }

    @AfterMethod
    public void tearDown() {
        if (page != null) page.close();
        if (context != null) context.close();
        if (browser != null) browser.close();
        if (pw != null) pw.close();
    }


}
