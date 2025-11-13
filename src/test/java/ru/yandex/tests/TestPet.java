package ru.yandex.tests;

import io.github.artsok.RepeatedIfExceptionsTest;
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
        Response response = apiClient.AddNewPetResponse(pet);

        response.then().statusCode(200);
        Long createdId = response.jsonPath().getLong("id");
        this.pet.setId(createdId);

        Thread.sleep(15000);
    }

    @Test
    void shouldUploadImageForPet() {
        File imageFile = new File("src/test/resources/test-pet.jpg");
        UploadImage uploadImage = new UploadImage(
                pet.getId(),
                "test",
                imageFile
        );

        apiClient.UploadImageResponse(uploadImage).then()
                .statusCode(200)
                .body("code", equalTo(200))
                .body("type", equalTo("unknown"));
    }

    @Test
    void shouldUpdateExistPet() {
        String newName = "NewName";
        pet.setName(newName);

        apiClient.UpdatePetResponse(pet).then()
                .statusCode(200)
                .body("name", equalTo(newName));
    }

    @Test
    void shouldGetPetsByStatus() {
        apiClient.FindByStatusResponse(pet.getStatus()).then()
                .statusCode(200)
                .body("$", hasSize(greaterThan(0)))
                .body("[0].id", notNullValue())
                .body("[0].name", notNullValue())
                .body("status", everyItem(equalTo(pet.getStatus())));
    }

    @Test
    void shouldGetExistPetById() {
        apiClient.FindByPetIdResponse(pet.getId()).then()
                .statusCode(200)
                .body("id", equalTo((int) pet.getId()));
    }

    @RepeatedIfExceptionsTest(repeats = 3)
    void shouldUpdatePetWithFormData() throws InterruptedException {
        String newName = "Timosha";
        String newStatus = "other status";

        pet.setName(newName);
        pet.setStatus(newStatus);

        apiClient.UpdatePetWithFormDataResponse(pet, newName, newStatus).then()
                .statusCode(200)
                .body("code", equalTo(200))
                .body("message", equalTo(String.valueOf(pet.getId())));

        Thread.sleep(15000);

        apiClient.FindByPetIdResponse(pet.getId()).then()
                .body("name", equalTo(newName))
                .body("status", equalTo(newStatus));
    }
}
