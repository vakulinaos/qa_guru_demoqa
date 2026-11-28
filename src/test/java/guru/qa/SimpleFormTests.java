package guru.qa;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;

@DisplayName("Тесты для проверки простой формы")
public class SimpleFormTests extends TestBase {

    @BeforeEach
    void setUp() {
        open("/text-box.html");
    }

    @CsvFileSource(resources = "/test_data/simpleForm.csv")
    @ParameterizedTest(name = "При отправке формы с заполненными полями {0}, {1}, {2}, {3} данные успешно отображаются в блоке результата")
    void whenFilledAndSubmittedThenResultIsDisplayedTest(String userName, String userEmail, String currentAddress, String permanentAddress) {
        $("#userName").setValue(userName);
        $("#userEmail").setValue(userEmail);
        $("#currentAddress").setValue(currentAddress);
        $("#permanentAddress").setValue(permanentAddress);
        $("#submit").click();

        $("#output #name").shouldHave(text(userName));
        $("#output #email").shouldHave(text(userEmail));
        $("#output #currentAddress").shouldHave(text(currentAddress));
        $("#output #permanentAddress").shouldHave(text(permanentAddress));
    }

    @Test
    @DisplayName("Отправка пустой формы не должна заполнять блок результата")
    void submitEmptyFormShouldNotFillResultBlockTest() {
        $("#submit").click();

        $("#output #name").shouldHave(text("Name:"));
        $("#output #email").shouldHave(text("Email:"));
        $("#output #currentAddress").shouldHave(text("Current Address :"));
        $("#output #permanentAddress").shouldHave(text("Permananet Address :"));
    }
}
