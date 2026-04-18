package stepDefinition;

import base.BaseTest;
import io.cucumber.java.en.*;
import pageObject.LoginPage;

public class A_loginsStep {

    LoginPage loginPage;

    @Given("user is home page")
    public void user_is_home_page() {

        BaseTest.getDriver().get("https://automationplayground.com/crm/");
        System.out.println("Home page opened");
    }

    @When("clicks login")
    public void clicks_login() {

        loginPage = new LoginPage(BaseTest.getDriver());
        loginPage.getSignInBtn().click();
    }

    @When("user enters email {string} and password {string}")
    public void user_enters_email_and_password(String email, String password) {

        loginPage.getEmail().sendKeys(email);
        loginPage.getPassword().sendKeys(password);
    }

    @Then("user is sucessfully logged in")
    public void user_is_sucessfully_logged_in() {

        loginPage.getSubmitBtn().click();
        System.out.println("Login submitted");
    }
}