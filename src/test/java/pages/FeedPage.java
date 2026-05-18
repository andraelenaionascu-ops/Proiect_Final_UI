package pages;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.By;

import java.time.Duration;

import static com.codeborne.selenide.Selenide.$;

public class FeedPage {
    // 1. Locatori
    private SelenideElement postTextArea = $(By.name("post_text"));
    private SelenideElement submitPostBtn = $(By.name("post"));
    private SelenideElement firstPost = $(".post_body_content"); // Clasa CSS pentru postari
    private SelenideElement searchBar = $(By.name("q"));

    // 2. Metode pentru Postare
    public void typePost(String text) {
        postTextArea.shouldBe(Condition.visible).setValue(text);
    }

    public void clickPostButton() {
        submitPostBtn.shouldBe(Condition.enabled).click();
    }

    public void verifyPostIsVisible(String text) {
        // Am adaugat Duration.ofSeconds(10) pentru a astepta postarea sa apara pe server
        // Selenide va verifica in bucla timp de 10 secunde inainte sa dea eroare
        firstPost.shouldHave(Condition.text(text), Duration.ofSeconds(10));
    }

    // 3. Metode pentru Cautare
    public void searchForUser(String username) {
        searchBar.shouldBe(Condition.visible).setValue(username).pressEnter();
    }

    public void clickOnUserResult(String username) {
        $(By.linkText(username)).shouldBe(Condition.visible).click();
    }
}