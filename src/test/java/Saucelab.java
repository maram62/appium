

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.ios.options.XCUITestOptions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.HashMap;

public class Saucelab {

    @Test
    public void TestGoogle() throws InterruptedException , MalformedURLException {
        UiAutomator2Options options =new UiAutomator2Options();
        options.setPlatformName("Android");
        options.setDeviceName("R58M34VVQNP");
        options.withBrowserName("Chrome");
        options.setCapability("chromedriverAutodownload", true);
        URL appiumServer =new URL("http://127.0.0.1:4723/");
        AndroidDriver driver =new AndroidDriver(appiumServer,options);
        driver.manage().timeouts().implicitlyWait((Duration.ofSeconds(30)));
        driver.get("https://www.saucedemo.com/");
        Thread.sleep(3000);
        WebElement username =driver.findElement(By.id("user-name"));



    }
}
