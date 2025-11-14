package Page;

import Utillites.Base;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public class Cart extends Base {
    public Cart(AppiumDriver driver) {
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this); // Mobile
    }
    @iOSXCUITFindBy(iOSClassChain = "**/XCUIElementTypeStaticText[`name == \"About \"`]")
    @AndroidFindBy(id="com.saucelabs.mydemoapp.android:id/cartIV")
    WebElement cartbutton;

    @iOSXCUITFindBy(iOSClassChain = "**/XCUIElementTypeStaticText[`name == \"About \"`]")
    @AndroidFindBy(accessibility = "Confirms products for checkout")
    WebElement checkoutbutton;

   public void checkoutpage() throws InterruptedException {
       Thread.sleep(2000);
       click(cartbutton);
       Thread.sleep(2000);
       click(checkoutbutton);
   }
}
