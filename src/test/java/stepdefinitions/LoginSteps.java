package stepdefinitions;

import com.codeborne.selenide.Condition;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.LoginPage;

import static com.codeborne.selenide.Selenide.$;

public class LoginSteps {

    LoginPage loginPage = new LoginPage();

    @Given("I am on the login page")
    public void iAmOnTheLoginPage() {
        loginPage.openHapify();
    }

    // Am adaugat parametri {string} pentru a primi datele din Scenario Outline
    @When("I login with email {string} and password {string}")
    public void iLoginWithEmailAndPassword(String email, String password) {
        loginPage.login(email, password);
    }

    // Pasul de verificare
    @Then("I should see the message {string}")
    public void iShouldSeeTheMessage(String expectedMessage) {
        // Cautam un element care contine textul așteptat (ex: un mesaj de eroare sau succes)
        $("body").shouldHave(Condition.text(expectedMessage));
    }
}