package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {
    WebDriver driver;

    public HomePage(WebDriver driver){
        this.driver = driver;
    }
    By todaysDeals = By.linkText("Today's Deals");
    By searchBox = By.id("twotabsearchtextbox");
    By searchButton = By.id("nav-search-submit-button");
   // By leftNavAll = By.id("nav-hamburger-menu");

    public void clickTodaysDeals(){
        driver.findElement(todaysDeals).click();
    }

    public void searchProduct(String product){
        driver.findElement(searchBox).sendKeys(product);
        driver.findElement(searchButton).click();
    }


    //No Need to code
    /*public void openLeftNavigation(){
        driver.findElement(leftNavAll).click();
    }*/
}
