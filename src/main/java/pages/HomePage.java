package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import base.BaseClass;
import java.time.Duration;

public class HomePage {

    WebDriver driver = BaseClass.driver;
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

    public void closePopup() {
        try {
            WebElement closeBtn = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.xpath("//span[contains(text(),'✕')]")
                    )
            );
            closeBtn.click();
        } catch (Exception e) {
            System.out.println("No popup");
        }
    }

    public void searchProduct(String product) {
        WebElement search = wait.until(
                ExpectedConditions.elementToBeClickable(By.name("q"))
        );
        search.sendKeys(product);
        search.sendKeys(Keys.ENTER);
    }
}