package signup;

import base.BaseClass;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import utilities.ExtentReportManager;


public class SuccessfulSignup extends BaseClass {
    @Test
    public void successfulSignup(){
        ExtentReports extent = ExtentReportManager.createInstance();
        ExtentTest test = extent.createTest("Successful Signup");
        test.pass("Test is passed");
        extent.flush();

        homePage.clickOnSignupLink();
        homePage.insertUserNameForSignup();
        homePage.insertPasswordForSignup();
        homePage.clickOnSignupButton();
        String message = homePage.getAlertText();
        String ref ="Sign up successful.";
        Assert.assertTrue(message.contains(ref));
        homePage.acceptAlert();
    }
}
