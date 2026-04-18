package pageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class AddCustomerPage {

    WebDriver driver;

    // Constructor
    public AddCustomerPage(WebDriver driver) {
        this.driver = driver;
    }

    // Locators
    By newCustomerBtn = By.xpath("//a[contains(text(),'New Customer')]");
    By emailText = By.xpath("//div[contains(text(),'email')]");
    
    By firstName = By.xpath("//input[@id='FirstName']");
    By lastName = By.xpath("//input[@id='LastName']");
    By city = By.xpath("//input[@id='City']");
    By state = By.xpath("//select[@id='StateOrRegion']");
    By femaleRadio = By.xpath("//input[@value='female']");
    By maleRadio = By.xpath("//input[@value='male']");
    By submitBtn = By.xpath("//button[@class='btn btn-primary']");
    By pageText = By.xpath("//div[@id='Success']");
    By signInButton = By.xpath("//a[contains(text(),'Sign In')]");
    
   


    // Actions

    public void clickNewCustomer() {
        driver.findElement(newCustomerBtn).click();
    }

    public void enterEmail(String mail) {
        driver.findElement(emailText).sendKeys(mail);
    }

    public void enterFirstName(String fname) {
        driver.findElement(firstName).sendKeys(fname);
    }

    public void enterLastName(String lname) {
        driver.findElement(lastName).sendKeys(lname);
    }

    public void enterCity(String cityName) {
        driver.findElement(city).sendKeys(cityName);
    }

    public void selectState(String stateName) {
        driver.findElement(state).sendKeys(stateName);
    }

    public void selectGender(String gender) {

        if (gender.equalsIgnoreCase("female")) {
            driver.findElement(femaleRadio).click();
        } else {
            driver.findElement(maleRadio).click();
        }
    }

    public void clickSubmit() {
        driver.findElement(submitBtn).click();
    }

    public String getSuccessMessage() {
        return driver.findElement(pageText).getText();
    }}

    // Reusable method
//
//    public void addNewCustomer(String mail, String fname, String lname,
//                               String cityName, String stateName, String gender) {
//
//        clickNewCustomer();
//        enterEmail(mail);
//        enterFirstName(fname);
//        enterLastName(lname);
//        enterCity(cityName);
//        selectState(stateName);
//        selectGender(gender);
//        clickSubmit();
//    }
//}