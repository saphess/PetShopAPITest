package ru.yandex.client;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import ru.yandex.models.Pet;
import ru.yandex.models.UploadImage;

import static io.restassured.RestAssured.given;

public class APIClientPet extends APIClientBase {
    private final RequestSpecification spec;

    public APIClientPet(RequestSpecification spec) {
        super(spec);
        this.spec = spec;
    }

    public Response AddNewPetResponse(Pet pet) {
        return given()
                .spec(spec)
                .body(pet)
                .when().post("/pet");
    }

    public Response UploadImageResponse(UploadImage uploadImage) {
        return given()
                .spec(spec)
                .contentType(ContentType.MULTIPART)
                .pathParam("petId", uploadImage.getPetId())
                .multiPart("file", uploadImage.getFile())
                .multiPart("additionalMetadata", uploadImage.getAdditionalMetadata())
                .when().post("/pet/{petId}/uploadImage");
    }

    public Response UpdatePetResponse(Pet pet) {
        return given()
                .spec(spec)
                .body(pet)
                .when().put("/pet");
    }

    public Response FindByStatusResponse(Pet pet) {
        return given()
                .spec(spec)
                .queryParams("status", pet.getStatus())
                .when().get("/pet/findByStatus");
    }

    public Response FindByPetIdResponse(long id) {
        return given()
                .spec(spec)
                .pathParam("petId", id).log().all()
                .when().get("/pet/{petId}");
    }

    public Response UpdatePetWithFormDataResponse(Pet pet, String newName, String newStatus) {
        return given()
                .spec(spec)
                .contentType(ContentType.URLENC)
                .pathParam("petId", pet.getId())
                .formParam("name", newName)
                .formParam("status", newStatus)
                .when().post("/pet/{petId}");
    }

    public Response DeletePetResponse(String apiKey, Pet pet) {
        return given()
                .spec(spec)
                .header("api_key", apiKey)
                .pathParam("petId", pet.getId())
                .when().delete("/pet/{petId}");
    }
}
