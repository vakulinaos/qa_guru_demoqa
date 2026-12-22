package guru.qa.tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import guru.qa.steps.WebSteps;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import guru.qa.pages.RegistrationPage;
import guru.qa.pages.TextBoxPage;
import org.openqa.selenium.chrome.ChromeOptions;

import java.nio.file.Paths;

import static com.codeborne.selenide.Selenide.closeWebDriver;

public class TestBase {
    RegistrationPage registrationPage = new RegistrationPage();
    TextBoxPage textBoxPage = new TextBoxPage();
    WebSteps steps = new WebSteps();

    @BeforeAll
    public static void beforeAll() {
        Configuration.pageLoadTimeout = 60_000;
        Configuration.baseUrl = Paths.get("src/test/resources/pages").toUri().toString();
        Configuration.browserSize = "1920x1080";
        Configuration.headless = true;
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--lang=ru-RU");
        Configuration.browserCapabilities = options;
        SelenideLogger.addListener("allure", new AllureSelenide());
    }

    @AfterEach
    public void afterEach() {
        closeWebDriver();
    }
}
