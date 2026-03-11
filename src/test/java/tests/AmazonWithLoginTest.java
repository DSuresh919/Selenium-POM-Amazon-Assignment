package tests;

import BaseTests.BaseTest;
import Pages.AddressPage;
import Pages.LoginPage;
import Pages.OrdersPage;
import Pages.ProductPage;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import utils.ConfigReader;

public class AmazonWithLoginTest  extends BaseTest {

    @Test
    public void login() {
        //WebDriver driver;
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(
                ConfigReader.getUsername("amazon.username"),
                ConfigReader.getUsername("amazon.password")
        );
        OrdersPage ordersPage = new OrdersPage(driver);
        ordersPage.goToPastOrders("2026");
        AddressPage addressPage = new AddressPage(driver);
        addressPage.goToYourAddresses();

        addressPage.addNewAddress(
                "Suresh Kumar",
                "9876543210",
                "500001",
                "Hitech City Road",
                "Hyderabad"
        );

        boolean result = addressPage.isAddressAdded("Suresh Kumar");
        if(result){
            System.out.println("Address added successfully");
        }else{
            System.out.println("Address not added");
        }
        ProductPage product = new ProductPage(driver);
        product.navigateToKindleBooks();
        String currentUrl = driver.getCurrentUrl();
        System.out.println("Navigated to Prime Reading successfully");
        //driver.navigate().back();

    }


}
