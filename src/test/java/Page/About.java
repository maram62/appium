package Page;

import Utillites.Base;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.support.PageFactory;

public class About extends Base {
    public About(AppiumDriver driver) {
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this); // Mobile
    }
    Menu menu;

    public void goToAboutScreen() {
        menu = new Menu(driver);
        menu.clickmenu();
        menu.clickabout();




    }


}
