package pageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LoginPage {

    WebDriver driver;

    // Locators
    By signInButton = By.xpath("//a[contains(text(),'Sign In')]");
    By email = By.xpath("//input[@type='email']");
    By password = By.xpath("//input[@type='password']");
    By submitButton = By.xpath("//button[@id='submit-id']");

    // Constructor
    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    // Page actions
    public WebElement getSignInBtn() {
        return driver.findElement(signInButton);
    }

    public WebElement getEmail() {
        return driver.findElement(email);
    }

    public WebElement getPassword() {
        return driver.findElement(password);
    }

    public WebElement getSubmitBtn() {
        return driver.findElement(submitButton);
    }
}