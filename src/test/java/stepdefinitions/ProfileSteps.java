package stepdefinitions;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.*;
import pages.ProfilePage;
import pages.LoginPage;
import java.util.Map;

public class ProfileSteps {

    ProfilePage profilePage = new ProfilePage();
    LoginPage loginPage = new LoginPage();

    @Given("I am logged in")
    public void iAmLoggedIn() {
        loginPage.openHapify();
        // Folosim datele tale din imagine
        loginPage.login("andra.ionascu@test.com", "Parola123!");
    }

    @When("I navigate to settings and update my profile:")
    public void iUpdateProfileName(DataTable dataTable) {
        // 1. Mergem la pagina de setari dand click pe roata dintata
        profilePage.goToSettings();

        // 2. Extragem datele din tabel
        Map<String, String> data = dataTable.asMap(String.class, String.class);
        String fName = data.get("first_name");
        String lName = data.get("last_name");

        // 3. Executam actiunea
        profilePage.updateName(fName, lName);
    }

    @Then("the profile is updated successfully")
    public void theProfileIsUpdatedSuccessfully() {
        profilePage.verifyUpdateSuccess();
    }
}