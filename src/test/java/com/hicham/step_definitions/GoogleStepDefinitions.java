package com.hicham.step_definitions;

import com.hicham.Utilities.BrowserUtils;
import com.hicham.Utilities.Driver;
import com.hicham.pages.GoogleSearchPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import org.openqa.selenium.Keys;

public class GoogleStepDefinitions {

    GoogleSearchPage googleSearchPage = new GoogleSearchPage();

    @When("user on the google search page")
    public void user_on_the_google_search_page() {
        Driver.getDriver().get("https://www.google.com");
    }

    @Then("user should see title is Google")
    public void user_should_see_title_is_google() {
        String actualTitle = Driver.getDriver().getTitle();
        String expectedTitle = "Google";
        Assert.assertEquals(actualTitle,expectedTitle);
    }

    @When("user search for apple")
    public void user_search_for_apple() {

        Driver.getDriver().get("https://www.google.com");
        googleSearchPage.searchBox.sendKeys("apple"+ Keys.ENTER);
    }

    @Then("user should see apple in the title")
    public void user_should_see_apple_in_the_title() {
        BrowserUtils.sleep(10);
        String actualTitle2 = Driver.getDriver().getTitle();
        String expectedTitle2 = "apple";
        Assert.assertEquals(actualTitle2,expectedTitle2);
    }
}
