package guru.qa;

import guru.qa.data.Gender;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.EnumSource;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.*;
import static guru.qa.data.RegistrationForm.*;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DisplayName("Тесты для проверки формы регистрации")
public class RegistrationFormTests extends TestBase {

    @BeforeEach
    void setUp() {
        open("/automation-practice-form.html");
        $(".practice-form-wrapper").shouldHave(text("Student Registration Form"));
        executeJavaScript("$('#fixedban').remove()");
        executeJavaScript("$('footer').remove()");
    }

    @Test
    @DisplayName("Проверка на успешное заполнение всех полей формы регистрации")
    void successfulFillFormTest() {
        $("#firstName").setValue(firstName);
        $("#lastName").setValue(lastName);
        $("#userEmail").setValue(userEmail);
        $("#genterWrapper").$(byText("Male")).click();
        $("#userNumber").setValue(userNumber);
        $("#dateOfBirthInput").click();
        $(".react-datepicker__month-select").selectOption("February");
        $(".react-datepicker__year-select").selectOption("2005");
        $(".react-datepicker__day--021:not(.react-datepicker__day--outside-month)").click();
        $("#subjectsInput").setValue("Arts").pressEnter();
        $("#hobbiesWrapper").$(byText("Sports")).click();
        $("#hobbiesWrapper").$(byText("Music")).click();
        $("#uploadPicture").uploadFromClasspath("img/test-image.jpg");
        $("#currentAddress").setValue(currentAddress);
        $("#state").click();
        $("#stateCity-wrapper").$(byText("Rajasthan")).click();
        $("#city").click();
        $("#stateCity-wrapper").$(byText("Jaipur")).click();
        $("#submit").click();

        $(".modal-dialog").should(appear);
        $("#example-modal-sizes-title-lg").shouldBe(text("Thanks for submitting the form"));
        $(".table-responsive").$(byText("Student Name")).parent().shouldHave(text("Ivan Ivanov"));
        $(".table-responsive").$(byText("Student Email")).parent().shouldHave(text(userEmail));
        $(".table-responsive").$(byText("Gender")).parent().shouldHave(text("Male"));
        $(".table-responsive").$(byText("Mobile")).parent().shouldHave(text(userNumber));
        $(".table-responsive").$(byText("Date of Birth")).parent().shouldHave(text("2005-02-21"));
        $(".table-responsive").$(byText("Subjects")).parent().shouldHave(text("Arts"));
        $(".table-responsive").$(byText("Hobbies")).parent().shouldHave(text("Sports, Music"));
        $(".table-responsive").$(byText("Picture")).parent().shouldHave(text("test-image.jpg"));
        $(".table-responsive").$(byText("Address")).parent().shouldHave(text(currentAddress));
        $(".table-responsive").$(byText("State and City")).parent().shouldHave(text("Rajasthan Jaipur"));
    }

    @Test
    @Tags({
            @Tag("SMOKE"),
            @Tag("REGRESS"),
    })
    @DisplayName("Проверка на успешное заполнение только обязательных полей формы регистрации")
    void successfulFillRequiredFieldsTest() {
        $("#firstName").setValue(firstName);
        $("#lastName").setValue(lastName);
        $("#genterWrapper").$(byText("Male")).click();
        $("#userNumber").setValue(userNumber);
        $("#submit").click();

        $(".modal-dialog").should(appear);
        $("#example-modal-sizes-title-lg").shouldBe(text("Thanks for submitting the form"));
        $(".table-responsive").$(byText("Student Name")).parent().shouldHave(text("Ivan Ivanov"));
        $(".table-responsive").$(byText("Gender")).parent().shouldHave(text("Male"));
        $(".table-responsive").$(byText("Mobile")).parent().shouldHave(text(userNumber));
        $(".table-responsive").$(byText("Student Email")).sibling(0).shouldHave(exactText("-"));
        $(".table-responsive").$(byText("Subjects")).sibling(0).shouldHave(exactText("-"));
        $(".table-responsive").$(byText("Hobbies")).sibling(0).shouldHave(exactText("-"));
        $(".table-responsive").$(byText("Picture")).sibling(0).shouldHave(exactText("-"));
        $(".table-responsive").$(byText("Address")).sibling(0).shouldHave(exactText("-"));
        $(".table-responsive").$(byText("State and City")).sibling(0).shouldHave(exactText("-"));
        $(".table-responsive").$(byText("Date of Birth")).sibling(0).shouldHave(exactText("-"));
    }

    @Test
    @DisplayName("Проверка на валидацию полей при отправке пустой формы регистрации")
    void submitEmptyFormTest() {
        $("#submit").click();

        $(".modal-content").shouldNotBe(appear);
        String validationMessage = executeJavaScript("return arguments[0].validationMessage;", $("#firstName"));
        assertTrue(validationMessage.contains("Заполните это поле."));
    }

    @Test
    @DisplayName("Проверка на валидацию поля номера телефона формы регистрации")
    void invalidMobileNumberTest() {
        $("#firstName").setValue(firstName);
        $("#lastName").setValue(lastName);
        $("#genterWrapper").$(byText("Male")).click();
        $("#userNumber").setValue("12345");
        $("#submit").click();

        $(".modal-content").shouldNotBe(appear);
        String validationMessage = executeJavaScript("return arguments[0].validationMessage;", $("#userNumber"));
        assertTrue(validationMessage.contains("Введите данные в указанном формате."));
    }

    @CsvSource(value = {
            "Ivanov | Адрес электронной почты должен содержать символ \"@\". В адресе \"Ivanov\" отсутствует символ \"@\".",
            "@ | Введите часть адреса до символа \"@\". Адрес \"@\" неполный."
    }, delimiter = '|')
    @ParameterizedTest(name = "Проверка на валидацию поля Email: при вводе {0} текст ошибки {1}")
    void invalidEmailFormatTest(String userEmail, String errorMessage) {
        $("#firstName").setValue(firstName);
        $("#lastName").setValue(lastName);
        $("#userEmail").setValue(userEmail);
        $("#genterWrapper").$(byText("Male")).click();
        $("#userNumber").setValue(userNumber);
        $("#submit").click();

        $(".modal-content").shouldNotBe(appear);
        String validationMessage = executeJavaScript("return arguments[0].validationMessage;", $("#userEmail"));
        assertTrue(validationMessage.contains(errorMessage));
    }

    @EnumSource(Gender.class)
    @ParameterizedTest(name = "Проверка выбора пола: {0}")
    void genderSelectionTest(Gender gender) {
        $("#firstName").setValue(firstName);
        $("#lastName").setValue(lastName);
        $("#userNumber").setValue(userNumber);
        $("#genterWrapper").$(byText(gender.getValue())).click();
        $("input[name='gender'][value='" + gender.getValue() + "']").shouldBe(selected);
        $("#submit").click();

        $(".table-responsive").$(byText("Gender")).parent()
                .shouldHave(text(gender.getValue()));
    }
}
