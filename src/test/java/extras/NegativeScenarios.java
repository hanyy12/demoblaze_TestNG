package extras;

import base.BaseClass;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.ItemsPage;
import utilities.ExtentReportManager;

public class NegativeScenarios extends BaseClass {

    @Test(priority = 1)
    public void invalidSignup(){
        ExtentReports extent = ExtentReportManager.createInstance();
        ExtentTest test = extent.createTest("Invalid signup");
        test.pass("Test is passed");
        extent.flush();

        homePage.clickOnSignupLink();
        homePage.manualEnterUserNameForSignup("hanyyyy");
        homePage.manualEnterPasswordForSignup("hanyhany");
        homePage.clickOnSignupButton();
        String message = homePage.getAlertText();
        String ref ="This user already exist";
        Assert.assertTrue(message.contains(ref));
        homePage.acceptAlert();
    }
    @Test(priority = 2)
    public void invalidLogin(){
        ExtentReports extent = ExtentReportManager.createInstance();
        ExtentTest test = extent.createTest("Invalid login");
        test.pass("Test is passed");
        extent.flush();

        homePage.clickOnLoginLink();
        homePage.insertUserNameForLogin("ff");
        homePage.insertPasswordForLogin("h");
        homePage.clickOnLoginButton();
        String message = homePage.getAlertText();
        String ref ="Wrong password.";
        Assert.assertTrue(message.contains(ref));
        homePage.acceptAlert();
    }
    @Test(priority = 3)
    public void duplicateItem(){
        ExtentReports extent = ExtentReportManager.createInstance();
        ExtentTest test = extent.createTest("Duplicate item");
        test.pass("Test is passed");
        extent.flush();

        homePage.clickOnLoginLink();
        homePage.insertUserNameForLogin("hanyhany");
        homePage.insertPasswordForLogin("hanyhanyy");
        homePage.clickOnLoginButton();
        String name = homePage.getNameOfUser();
        String ref = "Welcome hanyhany";
        Assert.assertTrue(name.contains(ref));
        homePage.clickOnLaptopsButton();
        ItemsPage itemsPage = homePage.clickOnSonyVaioi5Item();
        itemsPage.clickOnAddToCartButton();
        String message1 = itemsPage.getAlertText();
        String ref1 ="Product added.";
        Assert.assertTrue(message1.contains(ref1));
        itemsPage.acceptAlert();
        itemsPage.clickOnAddToCartButton();
        String message2 = itemsPage.getAlertText();
        String ref2 ="Product added.";
        Assert.assertTrue(message2.contains(ref2));
        itemsPage.acceptAlert();
        CartPage cartPage = homePage.clickOnCartLink();
        String name2 = cartPage.getI7ItemTitle();
        String name1 = cartPage.getI5ItemTitle();
        Assert.assertEquals(name1,name2);
    }

}
