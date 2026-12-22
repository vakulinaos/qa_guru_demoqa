package guru.qa.data;

import com.github.javafaker.Faker;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public class RegistrationFormData {

    private static final Map<String, List<String>> stateAndCity = Map.of(
            "NCR", List.of("Delhi", "Gurgaon", "Noida"),
            "Uttar Pradesh", List.of("Agra", "Lucknow", "Merrut"),
            "Haryana", List.of("Karnal", "Panipat"),
            "Rajasthan", List.of("Jaipur", "Jaiselmer")
    );

    static Faker faker = new Faker();
    private static final Date randomDate = faker.date().birthday(15, 50);
    public static String
            firstName = faker.name().firstName(),
            lastName = faker.name().lastName(),
            userEmail = faker.internet().emailAddress(),
            userNumber = String.valueOf(faker.number().digits(10)),
            invalidUserNumber = String.valueOf(faker.number().digits(5)),
            currentAddress = faker.address().fullAddress(),
            gender = getRandomGender(),
            hobby = getRandomHobbies(),
            day = new SimpleDateFormat("dd", Locale.ENGLISH).format(randomDate),
            month = new SimpleDateFormat("MMMM", Locale.ENGLISH).format(randomDate),
            year = new SimpleDateFormat("yyyy", Locale.ENGLISH).format(randomDate),
            dateOfBirth = year + "-" + monthNumber() + "-" + day,
            subject = getSubject(),
            pathImg = "img/test-image.jpg",
            img = "test-image.jpg",
            state = getState(),
            city = getCity(state),
            successfulModalTitle = "Thanks for submitting the form";


    public static String getRandomGender() {
        return faker.options().option("Male", "Female", "Other");
    }

    public static String getRandomHobbies() {
        return faker.options().option("Sports", "Reading", "Music");
    }

    private static String monthNumber() {
        return new SimpleDateFormat("MM", Locale.ENGLISH).format(randomDate);
    }

    public static String getSubject() {
        return faker.options().option(
                "Physics",
                "Chemistry",
                "Computer Science",
                "Commerce",
                "Accounting",
                "Economics",
                "Social Studies",
                "Civics",
                "Maths",
                "Arts",
                "Biology",
                "English",
                "History",
                "Hindi"
        );
    }

    public static String getState() {
        String[] states = stateAndCity.keySet().toArray(new String[0]);
        return faker.options().option(states);
    }

    public static String getCity(String state) {
        String[] cities = stateAndCity.get(state).toArray(new String[0]);
        return faker.options().option(cities);
    }
}
