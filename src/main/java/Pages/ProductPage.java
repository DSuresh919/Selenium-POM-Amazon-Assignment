package Pages;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.Assert.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

import static dev.failsafe.internal.util.Assert.*;

public class ProductPage {
    WebDriver driver;

    public ProductPage(WebDriver driver){
        this.driver = driver;
    }

    public void selectThirdDeal(){

        List<WebElement> deals = driver.findElements(
                By.xpath("//div[contains(@class,'GridItem-module__container')]"));
        if (deals.size() >= 3) {
            deals.get(2).click();   // 3rd element (index starts from 0)
        } else {
            System.out.println("Less than 3 deals available");
        }
    }

    public void addMinimumQuantity(){

        WebElement quantityDropdown = driver.findElement(
                By.xpath("//select[contains(@id,'quantity')]"));
        Select select = new Select(quantityDropdown);
        WebElement element = driver.findElement(By.id("add-to-cart-button"));
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0,1000)");
        select.selectByVisibleText("2");
        driver.findElement(By.id("quantity_2")).click();
        driver.findElement(By.xpath("(//*[@id=\"add-to-cart-button\"])[2]")).click();
        driver.findElement(By.id("nav-cart")).click();
        String actualQty = driver.findElement(
                        By.xpath("//span[text()='3']"))
                .getText();

      }
    public String getCartQuantity(){
        return driver.findElement(By.id("nav-cart-count")).getText();
    }
    public void getLastMobileDetails(){
        List<WebElement> items = driver.findElements(By.cssSelector(".s-title-instructions-style"));
        WebElement lastItem = items.get(items.size()-1);
        System.out.println("Last Mobile: " + lastItem.getText());
    }
    public void navigateToMobilePhones(){

        driver.findElement(By.id("nav-hamburger-menu")).click();

        driver.findElement(By.xpath("//div[text()='Mobiles, Computers']")).click();

        WebElement allMobiles = driver.findElement(By.linkText("All Mobile Phones"));
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", allMobiles);
        js.executeScript("arguments[0].click();", allMobiles);
    }

    public void navigateToKindleBooks(){

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

        driver.findElement(By.id("nav-hamburger-menu")).click();
        WebElement kindleMenu = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//div[text()='Kindle E-Readers & eBooks']")
                ));
        kindleMenu.click();

        WebElement primeReading = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.linkText("Prime Reading")
                ));
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", primeReading);

         WebElement searchBox = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("twotabsearchtextbox")));
        searchBox.sendKeys("books");

        driver.findElement(By.id("nav-search-submit-button")).click();

// Click first book from results
        WebElement firstBook = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("(//span[@class='a-truncate _c2Itd_truncate_2HCiY a-size-base-plus'])[1]")
                ));
        firstBook.click();

        WebElement dateprint = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//div[@id='mir-layout-DELIVERY_BLOCK-slot-PRIMARY_DELIVERY_MESSAGE_LARGE']")
                                        ));
        System.out.println(dateprint.getText());

   }


}
