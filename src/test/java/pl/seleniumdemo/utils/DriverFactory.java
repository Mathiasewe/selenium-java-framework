package pl.seleniumdemo.utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import java.io.IOException;

public class DriverFactory {

    private static final ThreadLocal<WebDriver> driverThreadLocal = new ThreadLocal<>();

    public static WebDriver getDriver() throws IOException {
        if (driverThreadLocal.get() == null) {
            String name = PropertiesLoader.loadProperty("browser.name");

            if (name.equals("firefox")) {
                driverThreadLocal.set(new FirefoxDriver());
            } else {
                driverThreadLocal.set(new ChromeDriver());
            }
        }
        return driverThreadLocal.get();
    }
        public static void quitDriver() {
            if (driverThreadLocal.get() != null) {
                driverThreadLocal.get().quit();
                driverThreadLocal.remove();
            }
        }
    }