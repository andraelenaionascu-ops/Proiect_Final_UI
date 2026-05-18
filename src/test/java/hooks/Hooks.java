package hooks;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks {
    @Before
    public void setup() {
        Configuration.browser = "chrome";
        Configuration.timeout = 5000; // așteaptă 5 secunde după elemente
    }

    @After
    public void tearDown() {
        Selenide.closeWebDriver();
    }
}
