package guru.qa.pages;

import com.codeborne.selenide.SelenideElement;
import guru.qa.components.CalendarComponent;
import guru.qa.data.Gender;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.*;

public class RegistrationPage {
    CalendarComponent calendar = new CalendarComponent();

    private SelenideElement practiceForm = $(".practice-form-wrapper");
    private SelenideElement firstNameInput = $("#firstName");
    private SelenideElement lastNameInput = $("#lastName");
    private SelenideElement userEmailInput = $("#userEmail");
    private SelenideElement userNumberInput = $("#userNumber");
    private SelenideElement subjectsInput = $("#subjectsInput");
    private SelenideElement currentAddressInput = $("#currentAddress");
    private SelenideElement dateOfBirthInput = $("#dateOfBirthInput");
    private SelenideElement genderContainer = $("#genterWrapper");
    private SelenideElement hobbiesContainer = $("#hobbiesWrapper");
    private SelenideElement fileSelect = $("#uploadPicture");
    private SelenideElement stateSelect = $("#state");
    private SelenideElement citySelect = $("#city");
    private SelenideElement stateCityContainer = $("#stateCity-wrapper");
    private SelenideElement submitButton = $("#submit");
    private SelenideElement modalDialog = $(".modal-dialog");
    private SelenideElement modalTitle = $("#example-modal-sizes-title-lg");
    private SelenideElement tableResponsive = $(".table-responsive");

    public RegistrationPage openPage() {
        open("/automation-practice-form.html");
        practiceForm.shouldHave(text("Student Registration Form"));
        executeJavaScript("$('#fixedban').remove()");
        executeJavaScript("$('footer').remove()");
        return this;
    }

    public RegistrationPage setFirstName(String value) {
        firstNameInput.setValue(value);
        return this;
    }

    public RegistrationPage setLastName(String value) {
        lastNameInput.setValue(value);
        return this;
    }

    public RegistrationPage setUserEmail(String value) {
        userEmailInput.setValue(value);
        return this;
    }

    public RegistrationPage setUserNumber(String value) {
        userNumberInput.setValue(value);
        return this;
    }

    public RegistrationPage setGender(String value) {
        genderContainer.$(byText(value)).click();
        return this;
    }

    public RegistrationPage setHobbies(String value) {
        hobbiesContainer.$(byText(value)).click();
        return this;
    }

    public RegistrationPage setSubjects(String value) {
        subjectsInput.setValue(value);
        $(byText(value)).click();
        return this;
    }

    public RegistrationPage setCurrentAddress(String value) {
        currentAddressInput.setValue(value);
        return this;
    }

    public RegistrationPage uploadPicture(String value) {
        fileSelect.uploadFromClasspath(value);
        return this;
    }

    public RegistrationPage setDateOfBirth(String day, String month, String year) {
        dateOfBirthInput.click();
        calendar.setDate(day, month, year);
        return this;
    }

    public RegistrationPage setState(String value) {
        stateSelect.click();
        stateCityContainer.$(byText(value)).click();
        return this;
    }

    public RegistrationPage setCity(String value) {
        citySelect.click();
        stateCityContainer.$(byText(value)).click();
        return this;
    }

    public RegistrationPage setStateAndCity(String state, String city) {
        setState(state);
        setCity(city);
        return this;
    }

    public RegistrationPage submitForm() {
        submitButton.click();
        return this;
    }

    public RegistrationPage checkModalAppears() {
        modalDialog.should(appear);
        return this;
    }

    public RegistrationPage checkModalNotAppears() {
        modalDialog.shouldNotBe(appear);
        return this;
    }

    public RegistrationPage checkModalTitle(String expectedTitle) {
        modalTitle.shouldBe(text(expectedTitle));
        return this;
    }

    public RegistrationPage checkResultValue(String fieldName, String expectedValue) {
        tableResponsive.$(byText(fieldName)).parent().shouldHave(text(expectedValue));
        return this;
    }

    public RegistrationPage checkResultEmpty(String fieldName, String expectedValue) {
        tableResponsive.$(byText(fieldName)).sibling(0).shouldHave(exactText(expectedValue));
        return this;
    }

    public String getFirstNameValidationMessage() {
        return executeJavaScript("return arguments[0].validationMessage;", firstNameInput);
    }

    public String getUserNumberValidationMessage() {
        return executeJavaScript("return arguments[0].validationMessage;", userNumberInput);
    }

    public String getUserEmailValidationMessage() {
        return executeJavaScript("return arguments[0].validationMessage;", userEmailInput);
    }

    public RegistrationPage checkGenderIsSelected(Gender gender) {
        $("input[name='gender'][value='" + gender.getValue() + "']").shouldBe(selected);
        return this;
    }
}
