package pl.seleniumdemo.utils;

import com.github.javafaker.Faker;
import pl.seleniumdemo.model.User;

public class UserFactory {

    private static final Faker FAKER = new Faker();

    public static User getRandomUser() {

        return new User(
                FAKER.name().firstName(),
                FAKER.name().lastName(),
                FAKER.phoneNumber().cellPhone(),
                FAKER.internet().emailAddress(),
                FAKER.internet().password(8, 15)
        );
    }
}
