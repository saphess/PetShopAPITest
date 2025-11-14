package ru.yandex.utils;

import com.github.javafaker.Faker;
import ru.yandex.models.Order;
import ru.yandex.models.Pet;
import ru.yandex.models.User;

import java.util.List;

import static ru.yandex.utils.DataGenerator.*;

public class CreateModels {
    static final Faker faker = new Faker();

    public static Pet createRandomPet() {
        return Pet.builder()
                .id(getRandomId())
                .category(
                        Pet.Category.builder()
                                .id(getRandomId())
                                .name(getRandomCategoryName())
                                .build()
                )
                .name(faker.dog().name())
                .photoUrls(List.of("url", "url"))
                .tags(List.of(Pet.Tags.builder()
                        .id(getRandomId())
                        .name("friendly")
                        .build()))
                .status(getRandomPetStatus())
                .build();
    }

    public static Order createRandomOrder(long petId, Boolean complete) {
        return Order.builder()
                .id(RandomGenerator.getRandomInt(1, 10))
                .petId(petId)
                .quantity(RandomGenerator.getRandomInt(1, 50))
                .shipDate(getFutureShipDate())
                .status(getRandomOrderStatus())
                .complete(complete)
                .build();
    }

    public static User createRandomUser() {
        return User.builder()
                .id(getRandomId())
                .username(getRandomLongString())
                .firstName(faker.name().firstName())
                .lastName(faker.name().lastName())
                .email(faker.internet().emailAddress())
                .password(faker.internet().password())
                .phone(faker.phoneNumber().phoneNumber())
                .userStatus(RandomGenerator.getRandomInt(0, 10))
                .build();
    }
}
