package Page;

import Utillites.Base;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import java.util.Arrays;
import java.util.List;
import java.util.Random;

import static java.lang.Thread.sleep;

public class Product extends Base {

    public Product(AppiumDriver driver) {
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this); // Mobile
    }

    @iOSXCUITFindBy(iOSClassChain = "iOS")
    @AndroidFindBy(uiAutomator = "new UiSelector().resourceId(\"com.saucelabs.mydemoapp.android:id/productIV\").instance(0)")
    WebElement sauceLabsBackpack;

    @iOSXCUITFindBy(iOSClassChain = "iOS")
    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Sauce Labs Backpack (green)\")")
    WebElement sauceLabsBackpack_green;

    @iOSXCUITFindBy(iOSClassChain = "iOS ")
    @AndroidFindBy(accessibility = "Tap to add product to cart")
    WebElement addToCartButton;

    public void addRandomProductToCart() throws InterruptedException {
        // قائمة المنتجات المتوفرة
        List<WebElement> products = Arrays.asList(
                sauceLabsBackpack,
                sauceLabsBackpack_green
        );

        // اختيار عنصر عشوائي
        Random random = new Random();
        WebElement randomProduct = products.get(random.nextInt(products.size()));
        Thread.sleep(2000);

        // الضغط على المنتج العشوائي
        randomProduct.click();
        Thread.sleep(2000);

        // الضغط على زر إضافة للسلة
     addToCartButton.click();

    }

}
