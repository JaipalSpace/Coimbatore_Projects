package com.employee.automation.utils;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.io.FileUtils;

/*
 * Utility class for capturing browser screenshots during test execution.
 * Saves timestamped PNG files in a dedicated /screenshots folder.
 * Helps with debugging, reporting, and visual test traceability.
 */
public class ScreenshotUtil {

    public static void captureScreenshot(WebDriver driver, String screenshotName) {
        try {
            TakesScreenshot ts = (TakesScreenshot) driver;
            File src = ts.getScreenshotAs(OutputType.FILE);

            // Define the folder path where screenshots should be stored
            String directoryPath = System.getProperty("user.dir") + "/screenshots";
            
            // Create directory if it doesn't exist
            File directory = new File(directoryPath);
            if (!directory.exists()) {
                directory.mkdirs();
            }

            // Generate timestamped screenshot file name
            String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
            String filePath = directoryPath + "/" + screenshotName + "_" + timeStamp + ".png";

            File dest = new File(filePath);
            FileUtils.copyFile(src, dest);

            System.out.println("Screenshot saved at: " + dest.getAbsolutePath());
        } catch (IOException e) {
            System.err.println("Failed to capture screenshot: " + e.getMessage());
        }
    }
    
    public static String captureScreenshotWithPath(WebDriver driver, String screenshotName) {
        String filePath = "";
        try {
            TakesScreenshot ts = (TakesScreenshot) driver;
            File src = ts.getScreenshotAs(OutputType.FILE);

            String directoryPath = System.getProperty("user.dir") + "/screenshots";
            File directory = new File(directoryPath);
            if (!directory.exists()) {
                directory.mkdirs();
            }

            String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
            filePath = directoryPath + "/" + screenshotName + "_" + timeStamp + ".png";

            File dest = new File(filePath);
            FileUtils.copyFile(src, dest);

            System.out.println("Screenshot saved at: " + dest.getAbsolutePath());
        } catch (IOException e) {
            System.err.println("Failed to capture screenshot: " + e.getMessage());
        }
        return filePath;
    }

}


//Allure reports ------------------------------------------------------

//package com.employee.automation.utils;
//
//import org.openqa.selenium.OutputType;
//import org.openqa.selenium.TakesScreenshot;
//import org.openqa.selenium.WebDriver;
//
//import java.io.File;
//import java.io.IOException;
//import java.io.ByteArrayInputStream;
//import java.text.SimpleDateFormat;
//import java.util.Date;
//
//import org.apache.commons.io.FileUtils;
//
///**
// * Utility class for capturing browser screenshots during test execution.
// * Supports both file-based storage (ExtentReports) and byte-based streaming (Allure).
// */
//public class ScreenshotUtil {
//
//    // Capture screenshot and save to local folder (used for ExtentReports)
//    public static void captureScreenshot(WebDriver driver, String screenshotName) {
//        try {
//            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
//            String directoryPath = System.getProperty("user.dir") + "/screenshots";
//            File directory = new File(directoryPath);
//            if (!directory.exists()) directory.mkdirs();
//
//            String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
//            String filePath = directoryPath + "/" + screenshotName + "_" + timeStamp + ".png";
//            File dest = new File(filePath);
//            FileUtils.copyFile(src, dest);
//            System.out.println("Screenshot saved at: " + dest.getAbsolutePath());
//        } catch (IOException e) {
//            System.err.println("Failed to capture screenshot: " + e.getMessage());
//        }
//    }
//
//    // Capture screenshot and return file path (for ExtentReports attachment)
//    public static String captureScreenshotWithPath(WebDriver driver, String screenshotName) {
//        String filePath = "";
//        try {
//            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
//            String directoryPath = System.getProperty("user.dir") + "/screenshots";
//            File directory = new File(directoryPath);
//            if (!directory.exists()) directory.mkdirs();
//
//            String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
//            filePath = directoryPath + "/" + screenshotName + "_" + timeStamp + ".png";
//            File dest = new File(filePath);
//            FileUtils.copyFile(src, dest);
//            System.out.println("Screenshot saved at: " + dest.getAbsolutePath());
//        } catch (IOException e) {
//            System.err.println("Failed to capture screenshot: " + e.getMessage());
//        }
//        return filePath;
//    }
//
//    // Capture screenshot and return byte array (for Allure attachments)
//    public static byte[] captureScreenshotAsBytes(WebDriver driver) {
//        try {
//            return ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
//        } catch (Exception e) {
//            System.err.println("Unable to capture screenshot bytes: " + e.getMessage());
//            return new byte[0];
//        }
//    }
//
//    // Optionally provide Allure-ready InputStream
//    public static ByteArrayInputStream captureScreenshotAsStream(WebDriver driver) {
//        return new ByteArrayInputStream(captureScreenshotAsBytes(driver));
//    }
//}
