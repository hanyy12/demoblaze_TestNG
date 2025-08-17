package pages;

import com.github.javafaker.Faker;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HomePage {
    WebDriver driver;
    WebDriverWait wait;

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    Faker faker = new Faker();



    //Locators
    private By homeLink = By.xpath("//a[contains(text(),'Home')]");
    private By cartLink = By.id("cartur");
    private By signupLink = By.id("signin2");
    private By loginLink = By.id("login2");
    private By loginUserNameField = By.id("loginusername");
    private By loginPasswordField = By.id("loginpassword");
    private By loginButton = By.cssSelector("button[onclick='logIn()']");
    private By nameOfUser = By.id("nameofuser");
    private By signupUserNameField = By.xpath("//*[@id='sign-username']");
    private By signupPasswordField = By.xpath("//*[@id='sign-password']");
    private By signupButton = By.cssSelector("button[onclick='register()']");
    private By laptopsButton = By.xpath("//a[contains(text(),'Laptops')]");
    private By sonyVaioi5Item = By.xpath("//a[contains(text(),'Sony vaio i5')]");
    private By sonyVaioi7Item = By.xpath("//a[contains(text(),'Sony vaio i7')]");





//Actions
    public void clickOnHomeLink(){
        driver.findElement(homeLink).click();
    }
    public void clickOnLoginLink(){
        driver.findElement(loginLink).click();
    }
    public void insertUserNameForLogin(String username){
        wait = new WebDriverWait(driver, Duration.ofSeconds(6));
        wait.until(ExpectedConditions.elementToBeClickable(loginUserNameField));
        driver.findElement(loginUserNameField).sendKeys(username);
    }
    public void insertPasswordForLogin(String password){
        driver.findElement(loginPasswordField).sendKeys(password);
    }
    public void clickOnLoginButton(){
        driver.findElement(loginButton).click();
    }
    public String getNameOfUser(){
        wait = new WebDriverWait(driver, Duration.ofSeconds(6));
        wait.until(ExpectedConditions.elementToBeClickable(nameOfUser));
        String nameOfTheUser = driver.findElement(nameOfUser).getText();
        return nameOfTheUser;
    }
    public void clickOnSignupLink(){
        driver.findElement(signupLink).click();
    }
    public void insertUserNameForSignup(){
        String username = faker.name().username();
        driver.findElement(signupUserNameField).sendKeys(username);
    }
    public void insertPasswordForSignup(){
        String password = faker.internet().password();
        driver.findElement(signupPasswordField).sendKeys(password);
    }
    public void manualEnterUserNameForSignup(String username){
        wait = new WebDriverWait(driver, Duration.ofSeconds(6));
        wait.until(ExpectedConditions.elementToBeClickable(signupUserNameField));
        driver.findElement(signupUserNameField).sendKeys(username);
    }
    public void manualEnterPasswordForSignup(String password){
        driver.findElement(signupPasswordField).sendKeys(password);
    }
    public void clickOnSignupButton(){
        driver.findElement(signupButton).click();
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
    public void clickOnLaptopsButton(){
        driver.findElement(laptopsButton);
    }
    public ItemsPage clickOnSonyVaioi5Item(){
        driver.findElement(sonyVaioi5Item).click();
        return new ItemsPage(driver);
    }
    public ItemsPage clickOnSonyVaioi7Item(){
        wait = new WebDriverWait(driver, Duration.ofSeconds(40));
        wait.until(ExpectedConditions.elementToBeClickable(sonyVaioi7Item));
        driver.findElement(sonyVaioi7Item).click();
        return new ItemsPage(driver);
    }
    public CartPage clickOnCartLink(){
        driver.findElement(cartLink).click();
        return new CartPage(driver);
    }
}