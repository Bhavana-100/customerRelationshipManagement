package stepDefinition;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import base.BaseTest;
import io.cucumber.java.en.*;
import pageObject.AddCustomerPage;
import pageObject.LoginPage;


public class B_AddNewCustomer {
	LoginPage loginPage;
	AddCustomerPage addCustomer;

	@Given("user is on customer details page")
	public void user_is_on_customer_details_page() {

	    BaseTest base = new BaseTest();

	    BaseTest.getDriver().get(base.getFrameworkUrl());

	    addCustomer = new AddCustomerPage(BaseTest.getDriver());
	}

    @When("user clicks on new customer button")
    public void user_clicks_on_new_customer_button() {
        addCustomer.clickNewCustomer();}

    @When("user enters email {string} and first name {string} and last name {string} and city {string} and state {string}")
    public void user_enters_customer_details(String email, String fname, String lname, String city, String state) throws InterruptedException {

        BaseTest.getDriver().findElement(By.id("EmailAddress")).sendKeys(email);
        BaseTest.getDriver().findElement(By.id("FirstName")).sendKeys(fname);
        BaseTest.getDriver().findElement(By.id("LastName")).sendKeys(lname);
        BaseTest.getDriver().findElement(By.id("City")).sendKeys(city);
        
        BaseTest.getDriver().findElement(By.id("StateOrRegion")).sendKeys(state);
    }

    @When("user selects gender as {string}")
    public void user_selects_gender_as(String gender) {

        if (gender.equalsIgnoreCase("female")) {
            BaseTest.getDriver().findElement(By.xpath("//input[@value='female']")).click();
        } else {
            BaseTest.getDriver().findElement(By.xpath("//input[@value='male']")).click();
        }
    }

    @When("user clicks on submit button")
    public void user_clicks_on_submit_button() {

        WebDriverWait wait =
            new WebDriverWait(BaseTest.getDriver(), Duration.ofSeconds(15));

        WebElement btn = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//button[text()='Submit']")));

        ((JavascriptExecutor) BaseTest.getDriver())
                .executeScript("arguments[0].scrollIntoView(true);", btn);

        wait.until(ExpectedConditions.elementToBeClickable(btn));

        try {
            btn.click();
        } catch (Exception e) {
            ((JavascriptExecutor) BaseTest.getDriver())
                .executeScript("arguments[0].click();", btn);
        }
    }

    @Then("new customer should be created successfully")
    public void new_customer_should_be_created_successfully() {

        WebDriverWait wait =
                new WebDriverWait(BaseTest.getDriver(), Duration.ofSeconds(10));

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//div[@id='Success']")));

        String text = addCustomer.getSuccessMessage();

        System.out.println(text);
    }
}