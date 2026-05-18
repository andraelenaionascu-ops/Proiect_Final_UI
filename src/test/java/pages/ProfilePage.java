package pages;

import com.codeborne.selenide.SelenideElement;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Condition.*;
import org.openqa.selenium.By;

public class ProfilePage {
    // Elementele din pagina de setari (image_38803b.png)
    private SelenideElement firstNameField = $(By.name("first_name"));
    private SelenideElement lastNameField = $(By.name("last_name"));
    private SelenideElement updateDetailsButton = $(By.name("update_details"));

    // Iconita de setari din header (image_388400.png)
    private SelenideElement settingsIcon = $(".fa-cog");

    public void goToSettings() {
        settingsIcon.click();
    }

    public void updateName(String firstName, String lastName) {
        firstNameField.clear(); // Important: curatam campul inainte
        firstNameField.setValue(firstName);

        lastNameField.clear();
        lastNameField.setValue(lastName);

        updateDetailsButton.click();
    }

    public void verifyUpdateSuccess() {
        // Verificam daca a aparut mesajul de succes sau daca campul are noua valoare
        firstNameField.shouldHave(value("QA Andra"));
    }
}