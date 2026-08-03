package com.qa.awc.utility;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

import com.microsoft.playwright.Page;

public class ScreenshotUtil {

    public static String captureScreenshot(Page page, String testName) {

        String path = System.getProperty("user.dir")
                + "/test-output/screenshots/"
                + testName + ".png";

        try {

            Files.createDirectories(Paths.get(
                    System.getProperty("user.dir")
                    + "/test-output/screenshots"));

            page.screenshot(new Page.ScreenshotOptions()
                    .setPath(Paths.get(path))
                    .setFullPage(true));

        } catch (IOException e) {
            e.printStackTrace();
        }

        return path;
    }

}