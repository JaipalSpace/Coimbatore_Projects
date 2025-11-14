package com.employee.automation.utils;

import io.qameta.allure.Allure;
import java.io.ByteArrayInputStream;

public class AllureReportUtil {

    // Log a basic step
    public static void log(String message) {
        Allure.step(message);
    }

    // Attach plain text (like API response, logs)
    public static void attachText(String name, String content) {
        Allure.addAttachment(name, content);
    }

    // Attach screenshot bytes
    public static void attachScreenshot(String name, byte[] screenshotBytes) {
        Allure.addAttachment(name, "image/png", new ByteArrayInputStream(screenshotBytes), ".png");
    }
}
