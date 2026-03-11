package Pages;

import Loginpagelocators.OrdersPageLocators;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.WaitUtils;

public class OrdersPage {
    private final WebDriver driver;
    private final WaitUtils waitUtils;

    public OrdersPage(WebDriver driver) {
        this.driver = driver;
        this.waitUtils = new WaitUtils(driver);
    }

    public void goToPastOrders(String filterText) {
        clickElement(OrdersPageLocators.ORDERS_LINK);
        clickElement(OrdersPageLocators.TIME_FILTER_DROPDOWN);
        //driver.findElement(By.xpath("//*[@id=\"a-autoid-1\"]")).click();
        clickElement(OrdersPageLocators.timeFilterOption(filterText));
    }

    private void clickElement(By locator) {
        waitUtils.waitElementToBeClickable(locator);
        driver.findElement(locator).click();
    }
}
