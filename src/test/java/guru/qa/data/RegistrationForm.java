package guru.qa.data;

import com.github.javafaker.Faker;

public class RegistrationForm {

    static Faker faker = new Faker();

    public static String
            firstName = faker.name().firstName(),
            lastName = faker.name().lastName(),
            userEmail = faker.internet().emailAddress(),
            userNumber = String.valueOf(faker.number().digits(10)),
            invalidUserNumber = String.valueOf(faker.number().digits(5)),
            currentAddress = faker.address().fullAddress();
}
