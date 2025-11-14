package Tests;

import Page.*;
import Utillites.Base;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class LoginTest extends Base {
    Login Login;
    Menu Menu;
    @BeforeMethod
    public void setUpTest() {
        Login= new Login(driver);
        Menu=new Menu (driver);
    }
    @Test
    public void login() throws InterruptedException {
        Menu.gotologinpage();
        Login.loginForm("MARAM", "Pass");
    }
}
