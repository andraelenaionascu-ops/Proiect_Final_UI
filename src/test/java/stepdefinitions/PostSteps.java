package stepdefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.LoginPage;
import pages.FeedPage;

public class PostSteps {

    LoginPage loginPage = new LoginPage();
    FeedPage feedPage = new FeedPage();

    @Given("I am logged in and on the feed page")
    public void iAmLoggedInAndOnTheFeedPage() {
        loginPage.openHapify();
        loginPage.login("andra.ionascu@test.com", "Parola123!");
    }

    @When("I type {string} in the post box")
    public void iTypeInThePostBox(String content) {
        feedPage.typePost(content);
    }

    @And("I click the post button")
    public void iClickThePostButton() {
        feedPage.clickPostButton();
    }

    @Then("the new post should be visible on my feed")
    public void theNewPostShouldBeVisibleOnMyFeed() {
        // Verificam ultimul text trimis
        feedPage.verifyPostIsVisible("Salutare, acesta este un test automat!");
    }
}