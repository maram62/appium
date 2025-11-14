package Utillites;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.ios.options.XCUITestOptions;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.tracing.Status;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public class Base {
    protected AppiumDriver driver;

    String SAUCE_USERNAME = "Your User Name";
    String SAUCE_ACCESS_KEY = "Your Access Key";
    String SAUCE_URL = String.format("https://%s:%s@ondemand.eu-central-1.saucelabs.com:443/wd/hub", SAUCE_USERNAME, SAUCE_ACCESS_KEY); // make sure you are on the correct data center
    URL appiumServerUrl = null;

    @Parameters("platform")
    @BeforeClass(alwaysRun = true)
    public void setup(@Optional("android") String platform) {

        if (platform.equalsIgnoreCase("Android")){

            try {
                appiumServerUrl = new URL(" http://127.0.0.1:4723/"); // step-1
            } catch (MalformedURLException e) {
                throw new RuntimeException(e);
            }
//            String fileSeparator = File.separator;
//            String ProjectPath = System.getProperty("user.dir");


            // Step-2
            UiAutomator2Options options = new UiAutomator2Options();
            options.setApp("C:\\Users\\user\\IdeaProjects\\appium\\src\\main\\resources\\mda-2.2.0-25.apk");
            options.setAppPackage("com.saucelabs.mydemoapp.android");
            options.setAppActivity("com.saucelabs.mydemoapp.android.view.activities.SplashActivity");
            options.setDeviceName("R58M34VVQNP");
            //options.setUdid("emulator-5554");
            options.setPlatformName("Android");
            options.setAutomationName("UiAutomator2");
           // options.setNewCommandTimeout(Duration.ofSeconds(60));

            driver = new AndroidDriver(appiumServerUrl, options);
            wait = new WebDriverWait(driver, Duration.ofSeconds(10));



        } else if (platform.equalsIgnoreCase("iOS")){
            try {
                appiumServerUrl = new URL(SAUCE_URL);
            } catch (MalformedURLException e) {
                throw new RuntimeException(e);
            }


            XCUITestOptions options = new XCUITestOptions();
            options.setPlatformName("iOS");
            options.setAutomationName("XCUITest");
            options.setDeviceName("iPhone 15");
            options.setApp("storage:Use Your App ID");
            options.setIncludeSafariInWebviews(true);

            options.setCapability("sauce:options", new java.util.HashMap<String, Object>() {
                {
                    put("name", "iOS MyDemoApp Login Verification (Sauce)");
                    put("appiumVersion", "appium2-20250901");
                }
            });

            options.setNewCommandTimeout(Duration.ofSeconds(60));
            driver = new IOSDriver(appiumServerUrl, options);
            wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        }
        // driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));


    }




    @AfterClass(alwaysRun = true)
    public void teardown() {

        if (driver != null) {

            driver.quit();
        }
    }


    public void click(WebElement element){
        waitElementToBeVisible(element);
        element.click();
    }
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    protected void selectByVisibleText(WebElement element, String visibleText) {
        wait.until(ExpectedConditions.visibilityOf(element));
        Select dropdown = new Select(element);
        dropdown.selectByVisibleText(visibleText);
    }

    public String getText(WebElement element){
        waitElementToBeVisible(element);
        return element.getText();
    }

    public boolean isDisplayed(WebElement element){
        waitElementToBeVisible(element);
        return element.isDisplayed();
    }

    public void selectFromDropdown(WebElement element, String option) {
        Select select = new Select(element);
        select.selectByVisibleText(option);
    }

    public void scrollToElement(WebElement element) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript(
                "arguments[0].scrollIntoView({ behavior: 'smooth', block: 'center' });", element);
    }



    Utilities utils = new Utilities();

    public void sendKey(WebElement element, String text){
        waitElementToBeVisible(element);
        element.clear();
        element.sendKeys(text);
    }

    protected void waitElementToBeVisible(WebElement element) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(element));
    }



}
