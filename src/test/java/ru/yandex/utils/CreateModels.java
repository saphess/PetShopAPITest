package ru.yandex.utils;

import com.github.javafaker.Faker;
import ru.yandex.models.Pet;

import java.util.List;

import static ru.yandex.utils.DataGenerator.getRandomCategoryName;
import static ru.yandex.utils.DataGenerator.getRandomId;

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
                .status("available")
                .build();
    }
}
