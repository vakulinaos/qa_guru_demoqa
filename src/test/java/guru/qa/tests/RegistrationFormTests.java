package guru.qa.tests;

import guru.qa.data.Gender;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.EnumSource;

import static guru.qa.data.RegistrationForm.*;
import static guru.qa.data.RegistrationForm.userEmail;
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
                .setGender("Male")
                .setUserNumber(userNumber)
                .setDateOfBirth("21", "February", "2005")
                .setSubjects("Arts")
                .setHobbies("Sports")
                .setHobbies("Music")
                .uploadPicture("img/test-image.jpg")
                .setCurrentAddress(currentAddress)
                .setStateAndCity("Rajasthan", "Jaipur")
                .submitForm();

        registrationPage.checkModalAppears()
                .checkModalTitle("Thanks for submitting the form")
                .checkResultValue("Student Name", "Ivan Ivanov")
                .checkResultValue("Student Email", userEmail)
                .checkResultValue("Gender", "Male")
                .checkResultValue("Mobile", userNumber)
                .checkResultValue("Date of Birth", "2005-02-21")
                .checkResultValue("Subjects", "Arts")
                .checkResultValue("Hobbies", "Sports, Music")
                .checkResultValue("Picture", "test-image.jpg")
                .checkResultValue("Address", currentAddress)
                .checkResultValue("State and City", "Rajasthan Jaipur");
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
                .setGender("Male")
                .setUserNumber(userNumber)
                .submitForm();

        registrationPage.checkModalAppears()
                .checkModalTitle("Thanks for submitting the form")
                .checkResultValue("Student Name", "Ivan Ivanov")
                .checkResultValue("Gender", "Male")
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
                .setGender("Male")
                .setUserNumber("12345")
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
                .setGender("Male")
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
