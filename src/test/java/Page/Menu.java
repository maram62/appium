package Page;

import Utillites.Base;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidBy;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Menu extends Base {
    // Step-1
    public Menu(AppiumDriver driver) {
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this); // Mobile

    }

    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/menuIV")
    @iOSXCUITFindBy(iOSClassChain = "**/XCUIElementTypeButton[`name == \"More-tab-item\"`]")
    WebElement menu;

    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"About\")")
    @iOSXCUITFindBy(accessibility = "About-menu-item")
    WebElement about;

    @AndroidFindBy(accessibility = "Login Menu Item")
    @iOSXCUITFindBy(iOSClassChain = "Login Button")
    WebElement login;

    public void clickmenu(){
        click(menu);
    }
    public void clickabout(){
        click(about);
    }
    public void clicklogin(){
        click(login);
    }

    public void gotologinpage() throws InterruptedException {
        Thread.sleep(5000);

        clickmenu();
        Thread.sleep(5000);

        clicklogin();

    }









}
