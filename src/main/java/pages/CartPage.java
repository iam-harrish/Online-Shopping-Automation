package pages;

import java.time.Duration;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import base.BaseClass;

public class CartPage {

    WebDriver driver = BaseClass.driver;
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

    public int getTotalAmount() {

        By totalLocator = By.xpath("//*[normalize-space()='Total Amount']/following::*[contains(text(),'₹')][1]");

        int attempts = 0;
        while (attempts < 5) {
            try {
                WebElement total = wait.until(ExpectedConditions.visibilityOfElementLocated(totalLocator));

                wait.until(driver ->
                        total.isDisplayed() && !total.getText().isEmpty()
                );

                String text = total.getText();

                return Integer.parseInt(text.replaceAll("[^0-9]", ""));

            } catch (StaleElementReferenceException | TimeoutException e) {
                attempts++;
                System.out.println(" Retrying to get total... Attempt: " + attempts);
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException ignored) {}
            }
        }
        throw new RuntimeException(" Failed to fetch total amount after retries");
    }
}