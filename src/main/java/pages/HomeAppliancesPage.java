package pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;

import base.BaseClass;

public class HomeAppliancesPage {

    WebDriver driver = BaseClass.driver;
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

    public void waitForResults() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@data-id]")));
    }

    public void clickProduct(int index) {
        List<WebElement> products = driver.findElements(By.xpath("//div[@data-id]"));
        products.get(index).click();
    }
}