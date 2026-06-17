import base.TestBase;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Request;
import com.microsoft.playwright.options.BoundingBox;
import lombok.extern.slf4j.Slf4j;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.List;

@Slf4j
public class SSliderTest extends TestBase {

    @BeforeMethod
    public void setUp() {
        setUp("chrome", false, 1000);
    }

    @Test
    public void test() {
        String widId = "0011r00002K45eM_1386";
        String channelName = "Gaming News";
        int videoInChannelIndex = 2;
        String event = "cq1";

        page.navigate("https://demo.anyclip.com/");

        /** Moving from Home Page to the Player Page*/
        Locator shadow = page.locator("watch-application.notranslate");
        List<Locator> locators = shadow.getByLabel("Videos by channel").all();

        log.info("Home Page Number of Channels: {}",locators.size());

        Locator latestTeslaChannel = shadow
                .locator("div[aria-label='Videos by channel']")
                .filter(new Locator.FilterOptions().setHasText(channelName))
                .first();

        Locator shadowPlayerPage = page.locator("watch-application.notranslate");
        Locator widget = shadowPlayerPage.locator("div.w"+widId+".luminous-theme");

        Request particularEvent = page.waitForRequest(
                request -> {
                    String url = request.url();
                    String post = request.postData();

                    return url.contains(event)
                            || (post != null && post.contains(event));
                },
                () -> {
                    latestTeslaChannel.locator("[data-a='video-title']").nth(videoInChannelIndex).click();
                    /** Player Page*/

                    log.info("shadow count: {}", shadowPlayerPage.count());

                    log.info("widget count: {}", widget.count());

                    checkIfFormOpenedAndCloseIfNeedTo(widget, true);
                }
        );

        /** Player Page*/
        log.info("Event {} captured, URL: {}", event, particularEvent.url());
//
//        Locator shadowPlayerPage = page.locator("watch-application.notranslate");
//        log.info("shadow count: {}", shadowPlayerPage.count());
//
//        Locator widget = shadowPlayerPage.locator("div.w0011r00002K45eM_1386.luminous-theme");
//        log.info("widget count: {}", widget.count());
//
//        checkIfFormOpenedAndCloseIfNeedTo(widget, true);

        Locator playerContainer = widget.locator("div.ac-lre-player");
        log.info("player count: {}", playerContainer.count());
        log.info("player visible: {}", playerContainer.isVisible());

        BoundingBox box = playerContainer.boundingBox();

        playerContainer.click(new Locator.ClickOptions()
                .setPosition(box.width / 2, box.height / 2)
                .setForce(true));

        page.waitForTimeout(500);
        isPaused(playerContainer);

        Locator controlBar = playerContainer.locator("div.vjs-control-bar");
        System.out.println("control bars count: " + controlBar.count());

        getPlayerTimer(true, controlBar);

        Locator slider = controlBar.locator("div.vjs-progress-holder.vjs-slider.vjs-slider-horizontal");

        System.out.println("slider count: " + slider.count());
        System.out.println("slider visible: " + slider.isVisible());
        System.out.println("slider aria before: " + slider.getAttribute("aria-valuenow"));

        BoundingBox sliderBox = slider.boundingBox();

        System.out.println(sliderBox.width);
        System.out.println(sliderBox.height);

        slider.click(new Locator.ClickOptions()
                .setPosition(sliderBox.width * 0.75, sliderBox.height / 2)
                .setForce(true));

        page.waitForTimeout(500);

        System.out.println("slider aria after: " + slider.getAttribute("aria-valuenow"));
//        System.out.println("time after: " +
//                controlBar.locator(".vjs-current-time-display").innerText());
        getPlayerTimer(true, controlBar);

        Locator playBtn = controlBar.locator("button").filter(new Locator.FilterOptions().setHasText("Play")).first();
        playBtn.click();

        page.waitForTimeout(500);
        isPaused(playerContainer);

        page.waitForTimeout(1);
    }

    public boolean isPaused(Locator playerContainer) {
        Locator video = playerContainer.locator("video.vjs-tech");

        Boolean paused = (Boolean) video.evaluate("v => v.paused");
        Boolean ended = (Boolean) video.evaluate("v => v.ended");
        Double currentTime = (Double) video.evaluate("v => v.currentTime");

        log.info("paused: {}", paused);
        log.info("ended: {}", ended);
        log.info("currentTime: {}", currentTime);

        return paused;
    }

    public String getPlayerTimer(boolean elapsed, Locator controlBar) {
        String time;
        if (elapsed) {
            Locator elapsedTime = controlBar.locator("span.vjs-current-time-display");
            System.out.println("Elapsed time: " + elapsedTime.innerText());
            time = elapsedTime.innerText();
        } else {
            Locator videoDuration = controlBar.locator("span.vjs-duration-display");
            System.out.println("Duration: " + videoDuration.innerText());
            time = videoDuration.innerText();
        }
        return time;
    }

    public void checkIfFormOpenedAndCloseIfNeedTo(Locator widget, boolean doClose){
        Locator acfb = widget.locator("ac-lre-form-builder");
        if(acfb.isVisible()){
            log.info("Form is shown.");
            if(doClose){
                acfb.locator(".close-box").click();
            }
        }else{
            log.info("Form wasn't shown.");
        }
    }

}
