package guru.qa.tests;

import guru.qa.data.Gender;
import io.qameta.allure.Description;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.EnumSource;

import static guru.qa.data.RegistrationFormData.*;
import static io.qameta.allure.Allure.step;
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
            @Tag("AllureReports"),
    })
    @DisplayName("Проверка на успешное заполнение только обязательных полей формы регистрации")
    @Description("Чистый Selenide (с Listener)")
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
    @Tag("AllureReports")
    @DisplayName("Проверка на успешное заполнение только обязательных полей формы регистрации")
    @Description("Лямбда шаги через step")
    void successfulFillRequiredFieldsLambdaStepTest() {
        step("Открываем форму регистрации", () -> {
            registrationPage.openPage();
        });
        step("Заполняем обязательные поля", () -> {
            registrationPage.setFirstName(firstName)
                    .setLastName(lastName)
                    .setGender(gender)
                    .setUserNumber(userNumber);
        });
        step("Отправляем форму регистрации", () -> {
            registrationPage.submitForm();
        });
        step("Проверяем появление модального окна", () -> {
            registrationPage.checkModalAppears();
        });
        step("Проверяем заголовок модального окна", () -> {
            registrationPage.checkModalTitle(successfulModalTitle);
        });
        step("Проверяем успешное заполнение обязательных полей", () -> {
            registrationPage.checkResultValue("Student Name", firstName + " " + lastName)
                    .checkResultValue("Gender", gender)
                    .checkResultValue("Mobile", userNumber);
        });
        step("Проверяем, что остальные поля не заполнены", () -> {
            registrationPage.checkResultEmpty("Student Email", "-")
                    .checkResultEmpty("Date of Birth", "-")
                    .checkResultEmpty("Subjects", "-")
                    .checkResultEmpty("Hobbies", "-")
                    .checkResultEmpty("Picture", "-")
                    .checkResultEmpty("Address", "-")
                    .checkResultEmpty("State and City", "-");
        });
    }

    @Test
    @Tag("AllureReports")
    @DisplayName("Проверка на успешное заполнение только обязательных полей формы регистрации")
    @Description("Шаги с аннотацией @Step")
    void successfulFillRequiredFieldsAnnotatedStepTest() {
        steps.openPage();
        steps.setFirstName(firstName);
        steps.setLastName(lastName);
        steps.setGender(gender);
        steps.setUserNumber(userNumber);
        steps.submitForm();
        steps.checkModalAppears();
        steps.checkModalTitle(successfulModalTitle);
        steps.checkResultValue("Student Name", firstName + " " + lastName);
        steps.checkResultValue("Gender", gender);
        steps.checkResultValue("Mobile", userNumber);
        steps.checkResultEmpty("Student Email", "-");
        steps.checkResultEmpty("Date of Birth", "-");
        steps.checkResultEmpty("Subjects", "-");
        steps.checkResultEmpty("Hobbies", "-");
        steps.checkResultEmpty("Picture", "-");
        steps.checkResultEmpty("Address", "-");
        steps.checkResultEmpty("State and City", "-");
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
