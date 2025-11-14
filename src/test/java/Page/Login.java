package Page;

import Utillites.Base;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.PageFactory;

public class Login extends Base {
    // Step-1
    public Login(AppiumDriver driver) {
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this); // Mobile

    }
    Menu menu=null;
    public void setUp() {
        menu = new Menu(driver);

    }
    @iOSXCUITFindBy(iOSClassChain = "iOS locator...etc")
    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/nameET")
    WebElement userName;



    @iOSXCUITFindBy(iOSClassChain = "iOS locator...etc")
    @AndroidFindBy(uiAutomator = "new UiSelector().resourceId(\"com.saucelabs.mydemoapp.android:id/passwordET\")")
    WebElement password;




    @iOSXCUITFindBy(iOSClassChain = "iOS locator...etc")
    @AndroidFindBy(accessibility = "Tap to login with given credentials")
    WebElement loginBtn;


    @CacheLookup
    @iOSXCUITFindBy(iOSClassChain = "iOS locator...etc")
    @AndroidFindBy(xpath =
            "//android.widget.TextView[@resource-id=\"com.saucelabs.mydemoapp.android:id/passwordErrorTV\"]")
    WebElement errorMessage;


    public String getErrorMessage(){
        return getText(errorMessage);
    }

    private void enterUsername(String userName){
        sendKey(this.userName, userName);
    }


    private void enterPassword(String password){
        sendKey(this.password, password);
    }

    private void tapLoginBtn(){
        click(loginBtn);
    }


    public void loginForm(String username,String password) throws InterruptedException {
       // menu.clickmenu();
        Thread.sleep(5000);

        enterUsername(username);
        Thread.sleep(5000);

        enterPassword(password);
        Thread.sleep(5000);

        tapLoginBtn();
        Thread.sleep(5000);

    }






}
