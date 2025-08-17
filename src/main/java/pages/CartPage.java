package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CartPage {
    WebDriver driver;
    WebDriverWait wait;
    public CartPage(WebDriver driver) {
        this.driver=driver;
    }

    //Locators
    private By i7ItemTitle = By.xpath("((//tr[@class='success'])[1]//following-sibling::td)[1]");
    public By i7ItemPrice = By.xpath("((//tr[@class='success'])[1]//following-sibling::td)[2]");
    private By i5ItemTitle = By.xpath("(//tr[@class='success'])[2]/td[2]");
    public By i5ItemPrice = By.xpath("(//tr[@class='success'])[2]/td[3]");
    private By totalPriceField = By.id("totalp");
    private By placeOrderButton = By.cssSelector(".btn.btn-success");
    private By nameField = By.cssSelector("#name");
    private By countryField = By.cssSelector("#country");
    private By cityField = By.cssSelector("#city");
    private By cardField = By.cssSelector("#card");
    private By monthField = By.cssSelector("#month");
    private By yearField = By.cssSelector("#year");
    private By purchaseOrderButton = By.xpath("//*[@onclick='purchaseOrder()']");
    private By successPurchaseMessage = By.xpath("//h2[contains(text(),'Thank you for your purchase!')]");
    private By okButton = By.cssSelector(".confirm.btn.btn-lg.btn-primary");




    //Actions
    public String getI7ItemTitle (){
        wait =new WebDriverWait(driver, Duration.ofSeconds(20));
        wait.until(ExpectedConditions.presenceOfElementLocated(i7ItemTitle));
        String i7Title = driver.findElement(i7ItemTitle).getText();
        return i7Title;
    }
    public int getI7ItemPrice (){
        String i7Price = driver.findElement(i7ItemPrice).getText();
        double I7Price = Double.parseDouble(i7Price);
        int item1 = (int) I7Price;
        return item1;
    }
    public String getI5ItemTitle (){
        wait =new WebDriverWait(driver, Duration.ofSeconds(20));
        wait.until(ExpectedConditions.elementToBeClickable(placeOrderButton));
        String i5Title = driver.findElement(i5ItemTitle).getText();
        return i5Title;
    }
    public int getI5ItemPrice (){
        String i5Price = driver.findElement(i5ItemPrice).getText();
        double I5Price = Double.parseDouble(i5Price);
        int item2 = (int) I5Price;
        return item2;

    }
    public int getTotalPrice (){
        wait =new WebDriverWait(driver, Duration.ofSeconds(20));
        wait.until(ExpectedConditions.presenceOfElementLocated(i5ItemTitle));
        String totalPrice = driver.findElement(totalPriceField).getText();
        double total = Double.parseDouble(totalPrice);
        int totalAmount = (int) total;
        return totalAmount;


    }
    public void clickOnPlaceOrderButton(){
        driver.findElement(placeOrderButton).click();
    }
    public void insertName(String name){
        wait =new WebDriverWait(driver, Duration.ofSeconds(20));
        wait.until(ExpectedConditions.elementToBeClickable(nameField));
        driver.findElement(nameField).sendKeys(name);
    }
    public void insetCountry(String country){
        driver.findElement(countryField).sendKeys(country);
    }
    public void insertCity(String city){
        driver.findElement(cityField).sendKeys(city);
    }
    public void insertCard(String card){
        driver.findElement(cardField).sendKeys(card);
    }
    public void insertMonth(String month){
        driver.findElement(monthField).sendKeys(month);
    }
    public void insertYear(String year){
        driver.findElement(yearField).sendKeys(year);
    }
    public void clickOnPurchaseOrderButton(){
        driver.findElement(purchaseOrderButton).click();
    }
    public String getSuccessPurchaseMessage(){
        String message = driver.findElement(successPurchaseMessage).getText();
        return message;
    }
    public void clickOnOkButton(){
        driver.findElement(okButton).click();
    }
}
