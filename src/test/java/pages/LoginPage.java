package pages;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.By;

import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;

public class LoginPage {

    // 1. Locatori (Cautam elementele dupa Name sau ID)
    private SelenideElement emailField = $(By.name("log_email"));
    private SelenideElement passwordField = $(By.name("log_password"));
    private SelenideElement loginButton = $(By.name("login_button"));

    // 2. Metode care fac actiunile
    public void openHapify() {
        open("https://apps.qualiadept.eu/hapifyme/login_register.php");
    }

    public void login(String email, String password) {
        emailField.setValue(email);
        passwordField.setValue(password);
        loginButton.click();
    }
}