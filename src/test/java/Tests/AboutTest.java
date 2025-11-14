package Tests;

import Page.About;
import Utillites.Base;
import org.testng.annotations.Test;

public class AboutTest extends Base {
    About About;

    @Test
    public void testAboutScreenTitle() {
        About = new About(driver);
        About.goToAboutScreen();
    }
}
