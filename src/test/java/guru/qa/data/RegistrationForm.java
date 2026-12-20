package guru.qa.data;

import com.github.javafaker.Faker;

import java.util.concurrent.ThreadLocalRandom;

public class RegistrationForm {

    static Faker faker = new Faker();

    public static String
            firstName = faker.name().firstName(),
            lastName = faker.name().lastName(),
            userEmail = faker.internet().emailAddress(),
            userNumber = String.valueOf(faker.number().digits(10)),
            invalidUserNumber = String.valueOf(faker.number().digits(5)),
            currentAddress = faker.address().fullAddress(),
            gender = getRandomGender(),
            hobby = getRandomHobbies(),
            day = "21",
            month = "February",
            year = "2005",
            dateOfBirth = "2005-02-21",
            subject = "Arts",
            pathImg = "img/test-image.jpg",
            img = "test-image.jpg",
            state = "Rajasthan",
            city = "Jaipur",
            successfulModalTitle = "Thanks for submitting the form";


    public static String getRandomGender() {
        String[] genders = {"Male", "Female", "Other"};

        return getRandomItemFromStringArray(genders);
    }

    public static String getRandomHobbies() {
        String[] genders = {"Sports", "Reading", "Music"};

        return getRandomItemFromStringArray(genders);
    }

    public static String getRandomItemFromStringArray(String[] stringArray) {
        int arrayLength = stringArray.length;
        int randomIndex = getRandomInt(0, arrayLength - 1);

        return stringArray[randomIndex];
    }

    public static int getRandomInt(int min, int max) {
        return ThreadLocalRandom.current().nextInt(min, max + 1);
    }
}
