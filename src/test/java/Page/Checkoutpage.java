package Page;

import Utillites.Base;
import Utillites.Utilities;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public class Checkoutpage extends Base {

    // Step-1
    public Checkoutpage(AppiumDriver driver) {
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this); // Mobile

    }
    @AndroidFindBy(id="com.saucelabs.mydemoapp.android:id/fullNameET")
    WebElement fullname;
    @AndroidFindBy(id="com.saucelabs.mydemoapp.android:id/address1ET")
    WebElement address1;
    @AndroidFindBy(id="com.saucelabs.mydemoapp.android:id/address2ET")
    WebElement address2;
    @AndroidFindBy(id="com.saucelabs.mydemoapp.android:id/stateET")
    WebElement state;
    @AndroidFindBy(id="com.saucelabs.mydemoapp.android:id/cityET")
    WebElement city;
    @AndroidFindBy(id="com.saucelabs.mydemoapp.android:id/countryET")
    WebElement country;
    @AndroidFindBy(id="com.saucelabs.mydemoapp.android:id/zipET")
    WebElement zipcode;
    @AndroidFindBy(id="com.saucelabs.mydemoapp.android:id/paymentBtn")
    WebElement buttonpaymant;
    @AndroidFindBy(id="com.saucelabs.mydemoapp.android:id/nameET")
    WebElement fullnameorder;
    @AndroidFindBy(id="com.saucelabs.mydemoapp.android:id/cardNumberET")
    WebElement cardnumber;
    @AndroidFindBy(id="com.saucelabs.mydemoapp.android:id/securityCodeET")
    WebElement securitycode;
    @AndroidFindBy(id="com.saucelabs.mydemoapp.android:id/expirationDateET")
    WebElement expirationdate;
    @AndroidFindBy(id="com.saucelabs.mydemoapp.android:id/paymentBtn")
    WebElement revieworderbutton;
    @AndroidFindBy(id="com.saucelabs.mydemoapp.android:id/paymentBtn")
    WebElement placeOrder;
    @iOSXCUITFindBy(iOSClassChain = "iOS")
    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/thankYouTV")
    public WebElement thankYouMessage;
    public void checkout(String fullName,String address,String city,String zipCode, String country,
                         String cardNumber,String expirationDate, String securityCode) throws InterruptedException {
        Thread.sleep(2000);
        sendKey(this.fullname,fullName);
        Thread.sleep(2000);
        sendKey(this.address1,address);
        Thread.sleep(2000);
        sendKey(this.address2,address);
        Thread.sleep(2000);
        sendKey(this.city,city);
        Thread.sleep(2000);
        sendKey(this.zipcode,zipCode);
        Thread.sleep(2000);
        sendKey(this.country,country);
        Thread.sleep(2000);
        click(buttonpaymant);
        Thread.sleep(2000);
        sendKey(fullnameorder, fullName);
        Thread.sleep(2000);
        sendKey(this.cardnumber, cardNumber);
        Thread.sleep(2000);
        sendKey(this.expirationdate, expirationDate);
        Thread.sleep(2000);
        sendKey(this.securitycode, securityCode);
        Thread.sleep(2000);
        click(revieworderbutton);
        Thread.sleep(2000);
        click(placeOrder);
        Thread.sleep(2000);

    }

    public String getThankYouMessage() {
        return getText(thankYouMessage);
    }









}
