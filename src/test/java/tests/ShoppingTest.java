/*package tests;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.ScreenshotUtils;
import base.BaseClass;
import pages.*;
import utils.ExcelUtility;

public class FlipKartAutomation {
	HomePage home;
	HomeAppliancesPage results;
	ProductDetailsPage product;
	CartPage cart;
	ExcelUtility excel;
   @BeforeClass
   
   void setup() {
    	
       BaseClass.setup();

        home = new HomePage();
        results = new HomeAppliancesPage();
        product = new ProductDetailsPage();
        cart = new CartPage();
        excel = new ExcelUtility("testData/testData.xlsx", "Sheet1");
        
   }

   @Test
   void testPages() {

       BaseClass.pause(1);
       home.closePopup();
       ScreenshotUtils.takeScreenshot("home_page");

       BaseClass.pause(2);
       String keyword = excel.getCellData(1, 1);
       home.searchProduct(keyword);
       ScreenshotUtils.takeScreenshot("search_results");

       //First product
       results.waitForResults();
       results.clickProduct(0);
       BaseClass.pause(2);
       product.switchToNewTab();
       ScreenshotUtils.takeScreenshot("product_1");
       BaseClass.pause(1);
       product.addToCart();
       ScreenshotUtils.takeScreenshot("product_1_added");
       BaseClass.pause(2);
       product.goToCart();
       ScreenshotUtils.takeScreenshot("cart_after_first");
       BaseClass.pause(2);
       int total1 = cart.getTotalAmount();
       excel.setCellData(1, 2, String.valueOf(total1));
       System.out.println(" Total Amount = ₹" + total1);

       product.closeTabAndSwitchBack();

       //Second product
       results.waitForResults();
       results.clickProduct(1);
       BaseClass.pause(2);
       product.switchToNewTab();
       ScreenshotUtils.takeScreenshot("product_2");
       BaseClass.pause(2);
       product.addToCart();
       ScreenshotUtils.takeScreenshot("product_2_added");
       BaseClass.pause(2);
       product.goToCart();
       ScreenshotUtils.takeScreenshot("cart_after_second");
       BaseClass.pause(2);
       int total2 = cart.getTotalAmount();
       excel.setCellData(1, 3, String.valueOf(total2));
       System.out.println(" Updated Total Amount = ₹" + total2);
      
       // Expected total
       int expected = Math.max(total1, total2);
       excel.setCellData(1, 4, String.valueOf(expected));

       // Result
       String result = (total2 >= total1) ? "PASS" : "FAIL";
       excel.setCellData(1, 5, result);

     

       product.closeTabAndSwitchBack();
	
		excel.save();
		excel.close();

      
   }
  
  
   @AfterClass
   
   void quit() {
   
        BaseClass.quit();
   }
    
  
}
*/


package tests;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import base.BaseClass;
import pages.*;
import utils.ExcelUtility;

public class ShoppingTest {

    HomePage home;
    HomeAppliancesPage results;
    ProductDetailsPage product;
    CartPage cart;
    ExcelUtility excel;

    @BeforeClass
    @Parameters("browser")
    public void setup(String browser) {

        try {
            System.out.println(browser.toUpperCase()+" Browser is Launching.......");

            BaseClass.setup(browser);

            home = new HomePage();
            results = new HomeAppliancesPage();
            product = new ProductDetailsPage();
            cart = new CartPage();
            excel = new ExcelUtility("src/test/resources/TestData.xlsx", "Sheet1");

        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }
    @Test
    void testPages() {

        BaseClass.pause(1);
        home.closePopup();

        BaseClass.pause(2);
        String keyword = excel.getCellData(1, 0);
        home.searchProduct(keyword);

        // First product
        results.waitForResults();
        results.clickProduct(0);

        BaseClass.pause(2);
        product.switchToNewTab();

        BaseClass.pause(1);
        product.addToCart();

        BaseClass.pause(2);
        product.goToCart();

        BaseClass.pause(2);
        int total1 = cart.getTotalAmount();
        excel.setCellData(1, 1, String.valueOf(total1));
        System.out.println("Total Amount = ₹" + total1);

        product.closeTabAndSwitchBack();

        // Second product
        results.waitForResults();
        results.clickProduct(1);

        BaseClass.pause(2);
        product.switchToNewTab();

        BaseClass.pause(2);
        product.addToCart();

        BaseClass.pause(2);
        product.goToCart();

        BaseClass.pause(2);
        int total2 = cart.getTotalAmount();
        int price2 = total2-total1;
        excel.setCellData(1, 2, String.valueOf(price2));
        System.out.println("Updated Total Amount = ₹" + total2);

        // Expected total
        int expected = Math.max(total1, total2);
        excel.setCellData(1, 3, String.valueOf(expected));

        // Result
        String result = (total2 >= total1) ? "PASS" : "FAIL";
        System.out.println(result);
        excel.setCellData(1, 4, result);

        product.closeTabAndSwitchBack();

        excel.save();
        excel.close();
    }

    @AfterClass
    void quit() {
        BaseClass.quit();
    }
}
