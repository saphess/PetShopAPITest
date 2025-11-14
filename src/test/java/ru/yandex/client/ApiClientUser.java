package ru.yandex.client;

import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import ru.yandex.models.User;

import java.util.List;

import static io.restassured.RestAssured.given;

public class ApiClientUser extends APIClientBase {
    private final RequestSpecification spec;

    public ApiClientUser(RequestSpecification spec) {
        super(spec);
        this.spec = spec;
    }

    public Response createUser(User user) {
        return given()
                .spec(spec)
                .body(user)
                .when()
                .post("/user");
    }

    public Response deleteUser(User user) {
        return given()
                .spec(spec)
                .pathParam("username", user.getUsername())
                .when()
                .delete("/user/{username}");
    }

    public Response updateUser(User user, User newUser) {
        return given()
                .spec(spec)
                .pathParam("username", user.getUsername())
                .body(newUser)
                .when()
                .put("/user/{username}");
    }

    public Response getUserByUserName(User user) {
        return given()
                .spec(spec)
                .pathParam("username", user.getUsername())
                .when()
                .get("/user/{username}");
    }

    public Response loginUser(User user) {
        return given()
                .spec(spec)
                .queryParam("username", user.getUsername())
                .queryParam("password", user.getPassword())
                .when()
                .get("/user/login");
    }

    public Response logoutUser() {
        return given()
                .spec(spec)
                .when()
                .get("/user/logout");
    }

    public Response createUserWithArray(User[] user) {
        return given()
                .spec(spec)
                .body(user)
                .when()
                .post("/user/createWithArray");
    }

    public Response createUserWithList(List<User> user) {
        return given()
                .spec(spec)
                .body(user)
                .when()
                .post("/user/createWithList");
    }
}
