package guru.qa.steps;

import guru.qa.pages.RegistrationPage;
import io.qameta.allure.Step;

public class WebSteps {
    static RegistrationPage registrationPage = new RegistrationPage();

    @Step("Открываем форму регистрации")
    public void openPage() {
        registrationPage.openPage();
    }

    @Step("Заполняем поле имя значением {value}")
    public void setFirstName(String value) {
        registrationPage.setFirstName(value);
    }

    @Step("Заполняем поле фамилия значением {value}")
    public void setLastName(String value) {
        registrationPage.setLastName(value);
    }

    @Step("Заполняем поле номер телефона значением {value}")
    public void setUserNumber(String value) {
        registrationPage.setUserNumber(value);
    }

    @Step("Указываем пол {value}")
    public void setGender(String value) {
        registrationPage.setGender(value);
    }

    @Step("Отправляем форму регистрации")
    public void submitForm() {
        registrationPage.submitForm();
    }

    @Step("Проверяем появление модального окна")
    public void checkModalAppears() {
        registrationPage.checkModalAppears();
    }

    @Step("Проверяем, что заголовок модального окна содержит текст {expectedTitle}")
    public void checkModalTitle(String expectedTitle) {
        registrationPage.checkModalTitle(expectedTitle);
    }

    @Step("Проверяем, что поле {fieldName} содержит значение {expectedValue}")
    public void checkResultValue(String fieldName, String expectedValue) {
        registrationPage.checkResultValue(fieldName, expectedValue);
    }

    @Step("Проверяем, что поле {fieldName} не заполнено")
    public void checkResultEmpty(String fieldName, String expectedValue) {
        registrationPage.checkResultEmpty(fieldName, expectedValue);
    }
}
