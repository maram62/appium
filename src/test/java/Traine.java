import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.testng.annotations.Test;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public class Traine {
    AppiumDriver driver = null;
    @Test
    public void loginTest() {

        URL appiumServerUrl = null;
        try {
            appiumServerUrl = new URL("http://127.0.0.1:4723/"); // step-1
        } catch (MalformedURLException e) {
            throw new RuntimeException(e);
        }

        // Step-2
        UiAutomator2Options options = new UiAutomator2Options();
        options.setApp("C:\\Users\\user\\IdeaProjects\\appium\\src\\main\\resources\\mda-2.2.0-25.apk");
        options.setAppPackage("com.saucelabs.mydemoapp.android");
        options.setAppActivity("com.saucelabs.mydemoapp.android.view.activities.SplashActivity");
        options.setDeviceName("R58M34VVQNP");
        options.setPlatformName("Android");
        options.setAutomationName("UiAutomator2");
        options.setNewCommandTimeout(Duration.ofSeconds(60));

        driver = new AndroidDriver(appiumServerUrl, options);

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.findElement(AppiumBy.accessibilityId("View menu")).click();
        driver.findElement(AppiumBy.accessibilityId("Login Menu Item")).click();
        driver.findElement(AppiumBy.id("com.saucelabs.mydemoapp.android:id/nameET")).sendKeys("maram");
        driver.findElement(AppiumBy.id("com.saucelabs.mydemoapp.android:id/passwordET")).sendKeys("maram123");
        driver.findElement(AppiumBy.accessibilityId("Tap to login with given credentials")).click();
       // driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().text(\"Log In\")")).click();
       // driver.findElement(AppiumBy.xpath("//android.widget.EditText[@resource-id=\"com.saucelabs.mydemoapp.android:id/nameET\"]")).sendKeys("Faisal");

      //  driver.findElement(AppiumBy.id("com.saucelabs.mydemoapp.android:id/passwordET"))
            //    .sendKeys("Faisal123");

       // driver.findElement(AppiumBy.className("android.widget.Button")).click();

    }
    @Test
    public void loginTestkeyboard() throws InterruptedException {

        URL appiumServerUrl = null;
        try {
            appiumServerUrl = new URL("http://127.0.0.1:4723/"); // step-1
        } catch (MalformedURLException e) {
            throw new RuntimeException(e);
        }

        // Step-2
        UiAutomator2Options options = new UiAutomator2Options();
        options.setApp("C:\\Users\\user\\IdeaProjects\\appium\\src\\main\\resources\\mda-2.2.0-25.apk");
        options.setAppPackage("com.saucelabs.mydemoapp.android");
        options.setAppActivity("com.saucelabs.mydemoapp.android.view.activities.SplashActivity");
        options.setDeviceName("R58M34VVQNP");
        options.setPlatformName("Android");
        options.setAutomationName("UiAutomator2");
        options.autoGrantPermissions();// هاي ازا بدي ع كل صفحه اعطيه اذن الوصول او سماح
        options.fullReset();
        options.setNewCommandTimeout(Duration.ofSeconds(60));

        driver = new AndroidDriver(appiumServerUrl, options);

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.findElement(AppiumBy.accessibilityId("View menu")).click();
        driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().text(\"Log In\")")).click(); //هون بدل ال sendkeys حطيت click عشان يفتح الكيبور
        driver.findElement(AppiumBy.xpath(
                "//android.widget.EditText[@resource-id=\"com.saucelabs.mydemoapp.android:id/nameET\"]")).click();

        Thread.sleep(3000);
        ((AndroidDriver) driver).pressKey(new KeyEvent(AndroidKey.BACK));
        Thread.sleep(30000);

    }
}