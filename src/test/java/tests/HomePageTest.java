package tests;

import BaseTests.BaseTest;
import Pages.HomePage;
import Pages.ProductPage;
import org.testng.annotations.Test;

public class HomePageTest extends BaseTest {
    @Test
    public void testSearchMobiles(){

        HomePage home = new HomePage(driver);

       ProductPage product = new ProductPage(driver);

       home.searchProduct("Mobiles");
      // product.getLastMobileDetails();
    }

}
