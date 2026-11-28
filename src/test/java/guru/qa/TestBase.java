package guru.qa;

import com.codeborne.selenide.Configuration;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;

import java.nio.file.Paths;

import static com.codeborne.selenide.Selenide.closeWebDriver;

public class TestBase {
    @BeforeAll
    public static void beforeAll() {
        Configuration.pageLoadTimeout = 60_000;
        Configuration.baseUrl = Paths.get("src/test/resources/pages").toUri().toString();
        Configuration.browserSize = "1920x1080";
    }

    @AfterEach
    public void afterEach() {
        closeWebDriver();
    }
}
