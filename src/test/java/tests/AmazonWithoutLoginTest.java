package tests;

import BaseTests.BaseTest;
import Pages.HomePage;
import Pages.ProductPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AmazonWithoutLoginTest extends BaseTest {

    @Test
    public void testAddThirdDealToCart() {

        HomePage home = new HomePage(driver);
        ProductPage product = new ProductPage(driver);
        home.clickTodaysDeals();
        product.selectThirdDeal();
        product.addMinimumQuantity();
        String cartCount = product.getCartQuantity();
        Assert.assertEquals(cartCount, "3", "Cart count mismatch!");
        System.out.println("Test Passed - Cart Count is: " + cartCount);
    }

    @Test
    public void testSearchMobiles() {

        HomePage home = new HomePage(driver);
        ProductPage product = new ProductPage(driver);
        home.searchProduct("Mobiles");
        product.getLastMobileDetails();
        System.out.println("Search Mobiles Test Passed");
    }

    @Test
    public void testNavigation() {

        HomePage home = new HomePage(driver);
        ProductPage product = new ProductPage(driver);
        product.navigateToMobilePhones();
        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.toLowerCase().contains("mobile"),
                "Navigation to Mobile Phones failed!");
        System.out.println("Navigation Test Passed");
        driver.navigate().back();
    }
}