package guru.qa.tests;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;

@DisplayName("Тесты для проверки простой формы")
public class SimpleFormTests extends TestBase {

    @CsvFileSource(resources = "/test_data/simpleForm.csv")
    @ParameterizedTest(name = "При отправке формы с заполненными полями {0}, {1}, {2}, {3} данные успешно отображаются в блоке результата")
    void whenFilledAndSubmittedThenResultIsDisplayedTest(String userName, String userEmail, String currentAddress, String permanentAddress) {
        textBoxPage.openPage()
                .setUserName(userName)
                .setUserEmail(userEmail)
                .setCurrentAddress(currentAddress)
                .setPermanentAddress(permanentAddress)
                .submitForm();

        textBoxPage.checkField("name", userName)
                .checkField("email", userEmail)
                .checkField("currentAddress", currentAddress)
                .checkField("permanentAddress", permanentAddress);
    }

    @Test
    @DisplayName("Отправка пустой формы не должна заполнять блок результата")
    void submitEmptyFormShouldNotFillResultBlockTest() {
        textBoxPage.openPage()
                .submitForm();

        textBoxPage.checkField("name", "Name:")
                .checkField("email", "Email:")
                .checkField("currentAddress", "Current Address :")
                .checkField("permanentAddress", "Permananet Address :");
    }
}
