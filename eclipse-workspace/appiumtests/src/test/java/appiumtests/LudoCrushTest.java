package appiumtests;

import io.appium.java_client.MobileElement;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.remote.DesiredCapabilities;

import java.net.URL;

public class LudoCrushTest {

    static AppiumDriver<MobileElement> driver;

    public static void main(String[] args) {
        try {
            openTelegram();
        } catch (Exception exp) {
            System.out.println(exp.getCause());
            System.out.println(exp.getMessage());
            exp.printStackTrace();
        }
    }

    public static void openTelegram() throws Exception {
        DesiredCapabilities cap = new DesiredCapabilities();

        cap.setCapability("deviceName", "Galaxy A03s");
        cap.setCapability("udid", "R9PT50YNM8Y"); // Make sure this matches your connected device
        cap.setCapability("platformName", "Android");
        cap.setCapability("platformVersion", "13");

        cap.setCapability("appPackage", "org.telegram.messenger");
        cap.setCapability("appActivity", "org.telegram.messenger.OpenChatReceiver");

        URL url = new URL("http://127.0.0.1:4723/wd/hub");

        driver = new AppiumDriver<MobileElement>(url, cap);

        System.out.println("Application Started..");
    }
}
