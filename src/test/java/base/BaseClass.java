package base;

import java.net.URL;
import java.time.Duration;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import utils.ConfigReader;

public class BaseClass {
    public static AndroidDriver driver;

    public void setup() throws Exception {

        UiAutomator2Options options =
                new UiAutomator2Options();

        options.setPlatformName(
                ConfigReader.getProperty("platformName"));

        options.setDeviceName(
                ConfigReader.getProperty("deviceName"));

        options.setAutomationName(
                ConfigReader.getProperty("automationName"));

        options.setApp(
                ConfigReader.getProperty("appPath"));
        options.setCapability(
                "uiautomator2ServerInstallTimeout",
                60000);
        options.setCapability(
                "adbExecTimeout",
                60000);

        driver = new AndroidDriver(

                new URL(
                        ConfigReader.getProperty("appiumURL")),

                options);
       

        driver.manage()
                .timeouts()
                .implicitlyWait(
                        Duration.ofSeconds(60));

        System.out.println(
                "Application Started");
    }

    public void tearDown() {

        if (driver != null) {
        	driver.quit();

            System.out.println(
                    "Application Closed");
        }
    }


}
