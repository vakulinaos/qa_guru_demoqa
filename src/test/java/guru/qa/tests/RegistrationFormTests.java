package guru.qa.tests;

import guru.qa.data.Gender;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.EnumSource;

import static guru.qa.data.RegistrationForm.*;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DisplayName("Тесты для проверки формы регистрации")
public class RegistrationFormTests extends TestBase {

    @Test
    @DisplayName("Проверка на успешное заполнение всех полей формы регистрации")
    void successfulFillFormTest() {
        registrationPage.openPage()
                .setFirstName(firstName)
                .setLastName(lastName)
                .setUserEmail(userEmail)
                .setGender(gender)
                .setUserNumber(userNumber)
                .setDateOfBirth(day, month, year)
                .setSubjects(subject)
                .setHobbies(hobby)
                .uploadPicture(pathImg)
                .setCurrentAddress(currentAddress)
                .setStateAndCity(state, city)
                .submitForm();

        registrationPage.checkModalAppears()
                .checkModalTitle(successfulModalTitle)
                .checkResultValue("Student Name", firstName + " " + lastName)
                .checkResultValue("Student Email", userEmail)
                .checkResultValue("Gender", gender)
                .checkResultValue("Mobile", userNumber)
                .checkResultValue("Date of Birth", dateOfBirth)
                .checkResultValue("Subjects", subject)
                .checkResultValue("Hobbies", hobby)
                .checkResultValue("Picture", img)
                .checkResultValue("Address", currentAddress)
                .checkResultValue("State and City", state + " " + city);
    }

    @Test
    @Tags({
            @Tag("SMOKE"),
            @Tag("REGRESS"),
    })
    @DisplayName("Проверка на успешное заполнение только обязательных полей формы регистрации")
    void successfulFillRequiredFieldsTest() {
        registrationPage.openPage()
                .setFirstName(firstName)
                .setLastName(lastName)
                .setGender(gender)
                .setUserNumber(userNumber)
                .submitForm();

        registrationPage.checkModalAppears()
                .checkModalTitle(successfulModalTitle)
                .checkResultValue("Student Name", firstName + " " + lastName)
                .checkResultValue("Gender", gender)
                .checkResultValue("Mobile", userNumber)
                .checkResultEmpty("Student Email", "-")
                .checkResultEmpty("Date of Birth", "-")
                .checkResultEmpty("Subjects", "-")
                .checkResultEmpty("Hobbies", "-")
                .checkResultEmpty("Picture", "-")
                .checkResultEmpty("Address", "-")
                .checkResultEmpty("State and City", "-");
    }

    @Test
    @DisplayName("Проверка на валидацию полей при отправке пустой формы регистрации")
    void submitEmptyFormTest() {
        registrationPage.openPage()
                .submitForm();

        registrationPage.checkModalNotAppears();
        String message = registrationPage.getFirstNameValidationMessage();
        assertTrue(message.contains("Заполните это поле."));
    }

    @Test
    @DisplayName("Проверка на валидацию поля номера телефона формы регистрации")
    void invalidMobileNumberTest() {
        registrationPage.openPage()
                .setFirstName(firstName)
                .setLastName(lastName)
                .setGender(gender)
                .setUserNumber(invalidUserNumber)
                .submitForm();

        registrationPage.checkModalNotAppears();
        String message = registrationPage.getUserNumberValidationMessage();
        assertTrue(message.contains("Введите данные в указанном формате."));
    }

    @CsvSource(value = {
            "Ivanov | Адрес электронной почты должен содержать символ \"@\". В адресе \"Ivanov\" отсутствует символ \"@\".",
            "@ | Введите часть адреса до символа \"@\". Адрес \"@\" неполный."
    }, delimiter = '|')
    @ParameterizedTest(name = "Проверка на валидацию поля Email: при вводе {0} текст ошибки {1}")
    void invalidEmailFormatTest(String userEmail, String errorMessage) {
        registrationPage.openPage()
                .setFirstName(firstName)
                .setLastName(lastName)
                .setUserEmail(userEmail)
                .setGender(gender)
                .setUserNumber(userNumber)
                .submitForm();

        registrationPage.checkModalNotAppears();
        String message = registrationPage.getUserEmailValidationMessage();
        assertTrue(message.contains(errorMessage));
    }

    @EnumSource(Gender.class)
    @ParameterizedTest(name = "Проверка выбора пола: {0}")
    void genderSelectionTest(Gender gender) {
        registrationPage.openPage()
                .setFirstName(firstName)
                .setLastName(lastName)
                .setUserNumber(userNumber)
                .setGender(gender.getValue());

        registrationPage.checkGenderIsSelected(gender)
                .submitForm()
                .checkResultValue("Gender", gender.getValue());
    }
}
