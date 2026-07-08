package pages;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;

import base.BaseClass;

public class ProductDetailsPage {

    WebDriver driver = BaseClass.driver;
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

    String parentWindow;

    //Switch tab after clicking product
    public void switchToNewTab() {

        parentWindow = driver.getWindowHandle();

        wait.until(d -> driver.getWindowHandles().size() > 1);

        Set<String> windows = driver.getWindowHandles();

        for (String win : windows) {
            if (!win.equals(parentWindow)) {
                driver.switchTo().window(win);
                break;
            }
        }
    }

    public void addToCart() {

        By addToCart = By.xpath(
                "//button[contains(@class,'QqFHMw')] | //div[text()='Add to cart']"
        );

        try {
            wait.until(ExpectedConditions.elementToBeClickable(addToCart)).click();
        } catch (StaleElementReferenceException e) {
            wait.until(ExpectedConditions.elementToBeClickable(addToCart)).click();
        }

        System.out.println("Item added to cart");
    }


    public void goToCart() {
        By cart = By.xpath("//a[contains(@href,'viewcart')]");

        wait.until(ExpectedConditions.elementToBeClickable(cart)).click();


        wait.until(ExpectedConditions.urlContains("viewcart"));

        try {
            Thread.sleep(2000);
        } catch (InterruptedException ignored) {}
    }
    public void closeTabAndSwitchBack() {
        driver.close();
        driver.switchTo().window(parentWindow);
    }
}
