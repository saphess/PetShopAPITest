package ru.yandex.tests;

import io.restassured.response.Response;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ru.yandex.models.Pet;
import ru.yandex.models.UploadImage;
import ru.yandex.utils.CreateModels;

import java.io.File;

import static org.hamcrest.Matchers.*;

public class TestPet extends APITestBase {
    private Pet pet;

    @BeforeEach
    void shouldCreateNewPet() throws InterruptedException {
        this.pet = CreateModels.createRandomPet();
        Response response = apiClientPet.AddNewPetResponse(pet);

        response.then().statusCode(200);
        Long createdId = response.jsonPath().getLong("id");
        this.pet.setId(createdId);

        Thread.sleep(20000);
    }

    @Test
    void shouldUploadImageForPet() {
        File imageFile = new File("src/test/resources/test-pet.jpg");
        UploadImage uploadImage = new UploadImage(
                pet.getId(),
                "test",
                imageFile
        );

        apiClientPet.UploadImageResponse(uploadImage).then()
                .statusCode(200)
                .body("code", equalTo(200))
                .body("type", equalTo("unknown"));
    }

    @Test
    void shouldUpdateExistPet() {
        String newName = "NewName";
        pet.setName(newName);

        apiClientPet.UpdatePetResponse(pet).then()
                .statusCode(200)
                .body("name", equalTo(newName));
    }

    @Test
    void shouldGetPetsByStatus() {
        apiClientPet.FindByStatusResponse(pet).then()
                .statusCode(200)
                .body("$", hasSize(greaterThan(0)))
                .body("[0].id", notNullValue())
                .body("[0].name", notNullValue())
                .body("status", everyItem(equalTo(pet.getStatus())));
    }

    @Test
    void shouldGetExistPetById() throws InterruptedException {
        for (int i = 0; true; i++) {
            try {
                apiClientPet.FindByPetIdResponse(pet.getId()).then()
                        .statusCode(200)
                        .body("id", equalTo((int) pet.getId()));
                break;
            } catch (AssertionError e) {
                if (i == 5) throw e;
                Thread.sleep(2000);
            }
        }
    }

    @Test
    void shouldUpdatePetWithFormData() throws InterruptedException {
        String newName = "Timosha";
        String newStatus = "other status";

        pet.setName(newName);
        pet.setStatus(newStatus);

        for (int i = 0; true; i++) {
            try {
                apiClientPet.UpdatePetWithFormDataResponse(pet, newName, newStatus).then()
                        .statusCode(200)
                        .body("code", equalTo(200))
                        .body("message", equalTo(String.valueOf(pet.getId())));
                break;
            } catch (AssertionError e) {
                if (i == 5) throw e;
                Thread.sleep(2000);
            }
        }


        for (int i = 0; true; i++) {
            try {
                apiClientPet.FindByPetIdResponse(pet.getId()).then()
                        .body("name", equalTo(newName))
                        .body("status", equalTo(newStatus));
                break;
            } catch (AssertionError e) {
                if (i == 5) throw e;
                Thread.sleep(2000);
            }
        }
    }

    // + тесты на ручку DELETE pet
}
