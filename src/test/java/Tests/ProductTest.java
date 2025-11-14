package Tests;

import Page.*;
import Utillites.Base;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class ProductTest extends Base {
    Login Login;
    Product Product;
    Menu Menu;
    Cart Cart;
    Checkoutpage Checkoutpage;
    @BeforeMethod
    public void setUpTest() {
        Login= new Login(driver);
        Product = new Product(driver);
        Menu=new Menu (driver);
        Cart=new Cart(driver);
        Checkoutpage =new Checkoutpage(driver);
    }
    @Test
    public void login() throws InterruptedException {
        Menu.gotologinpage();
        Login.loginForm("MARAM", "Pass");
    }

    @Test
    public void testProducts_fullFlow() throws InterruptedException {
        Menu.gotologinpage();
        Login.loginForm("MARAM", "Pass");
        Product.addRandomProductToCart();
        Cart.checkoutpage();
        Checkoutpage.checkout("maram","Amman St", "Amman",
                "546", "Jordan", "123456789012",
                "12/26", "123");
          Thread.sleep(5000);
        Assert.assertEquals(Checkoutpage.getThankYouMessage(),"Thank you for your order");
    }
}
