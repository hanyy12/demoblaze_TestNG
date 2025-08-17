package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ItemsPage {
    WebDriver driver;
    WebDriverWait wait;
    public ItemsPage(WebDriver driver) {
        this.driver=driver;
    }

    //Locators
    private By addToCartButton = By.cssSelector(".btn.btn-success.btn-lg");




    //Actions
    public void clickOnAddToCartButton(){
        wait = new WebDriverWait(driver, Duration.ofSeconds(40));
        wait.until(ExpectedConditions.elementToBeClickable(addToCartButton));
        driver.findElement(addToCartButton).click();
    }
    public String getAlertText(){
        wait = new WebDriverWait(driver, Duration.ofSeconds(40));
        wait.until(ExpectedConditions.alertIsPresent());
        String message =driver.switchTo().alert().getText();
        return message;
         }
    public void acceptAlert(){

        driver.switchTo().alert().accept();
        }


    }

