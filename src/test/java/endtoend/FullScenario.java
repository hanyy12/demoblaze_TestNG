package endtoend;

import base.BaseClass;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.ItemsPage;
import utilities.ExtentReportManager;

public class FullScenario extends BaseClass {
    @Test
    public void PurchaseOfProducts() {
        ExtentReports extent = ExtentReportManager.createInstance();
        ExtentTest test = extent.createTest("Full Scenario");
        test.pass("Test is passed");
        extent.flush();

        // step 1
        homePage.clickOnLoginLink();
        homePage.insertUserNameForLogin("hanyyyy");
        homePage.insertPasswordForLogin("hanyhany");
        homePage.clickOnLoginButton();
        String name = homePage.getNameOfUser();
        String ref = "Welcome hanyyyy";
        Assert.assertTrue(name.contains(ref));
        // step 2
        homePage.clickOnLaptopsButton();
        ItemsPage itemsPage = homePage.clickOnSonyVaioi5Item();
        itemsPage.clickOnAddToCartButton();
        String message1 = itemsPage.getAlertText();
        String ref1 ="Product added.";
        Assert.assertTrue(message1.contains(ref1));
        itemsPage.acceptAlert();
        // step 3
        homePage.clickOnHomeLink();
        homePage.clickOnLaptopsButton();
        itemsPage = homePage.clickOnSonyVaioi7Item();
        itemsPage.clickOnAddToCartButton();
        String message2 = itemsPage.getAlertText();
        String ref2 ="Product added.";
        Assert.assertTrue(message2.contains(ref2));
        itemsPage.acceptAlert();
        // step 4
        CartPage cartPage = homePage.clickOnCartLink();
        String name2 = cartPage.getI7ItemTitle();
        String name2ref ="Sony vaio i7";
        Assert.assertTrue(name2.contains(name2ref));
        String name1 = cartPage.getI5ItemTitle();
        String name1ref ="Sony vaio i5";
        Assert.assertTrue(name1.contains(name1ref));
        int price1 = cartPage.getI5ItemPrice();
        Assert.assertTrue(driver.findElement(cartPage.i7ItemPrice).isDisplayed());
        int price2 = cartPage.getI7ItemPrice();
        Assert.assertTrue(driver.findElement(cartPage.i5ItemPrice).isDisplayed());
        // step 5
        int total = cartPage.getTotalPrice();
        int totalPrice = price1 + price2;
        Assert.assertEquals(totalPrice,total);
        // step 6
        cartPage.clickOnPlaceOrderButton();
        cartPage.insertName("hany");
        cartPage.insetCountry("egypt");
        cartPage.insertCity("cairo");
        cartPage.insertCard("12");
        cartPage.insertMonth("7");
        cartPage.insertYear("22");
        cartPage.clickOnPurchaseOrderButton();
        String  successMessage = cartPage.getSuccessPurchaseMessage();
        String refSuccessMessage ="Thank you for your purchase!";
        Assert.assertTrue(successMessage.contains(refSuccessMessage));
        cartPage.clickOnOkButton();
    }
}
