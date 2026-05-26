package org.example;

import com.microsoft.playwright.*;

public class Main {
    public static void main(String[] args) {
        try (Playwright playwright = Playwright.create()) {
            Browser browser = playwright.chromium().launch(
                    new BrowserType.LaunchOptions()
                            .setHeadless(false)
                            .setSlowMo(500)
            );

            Page page = browser.newPage();
            page.navigate("https://www.google.com");

            System.out.println("Title: " + page.title());

            browser.close();
        }
    }
}