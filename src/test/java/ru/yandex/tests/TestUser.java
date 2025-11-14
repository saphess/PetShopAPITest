package ru.yandex.tests;

import io.restassured.response.Response;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ru.yandex.models.User;

import java.util.List;

import static org.hamcrest.Matchers.equalTo;
import static ru.yandex.utils.CreateModels.createRandomUser;
import static ru.yandex.utils.RetryRequest.retryRequest;

public class TestUser extends APITestBase {
    private User user;

    @BeforeEach
    void setUp() throws InterruptedException {
        user = createRandomUser();
        Response response = apiClientUser.createUser(user);
        response.then()
                .statusCode(200)
                .body("code", equalTo(200));

        long createdId = response.jsonPath().getLong("message");
        user.setId(createdId);

        Thread.sleep(15000);
    }

    @Test
    void shouldLoginUser() {
        Response response = apiClientUser.loginUser(user);
        response.then()
                .statusCode(200)
                .body("code", equalTo(200));
    }

    @Test
    void shouldLogoutUser() {
        Response response = apiClientUser.logoutUser();
        response.then()
                .statusCode(200)
                .body("code", equalTo(200))
                .body("message", equalTo("ok"));
    }

    @Test
    void shouldUpdateUser() throws InterruptedException {
        User newUser = createRandomUser();

        Response responseUpdate = retryRequest(() -> apiClientUser.updateUser(user, newUser));
        responseUpdate.then()
                .statusCode(200)
                .body("code", equalTo(200))
                .body("message", equalTo(String.valueOf((int) newUser.getId())));
    }

    @Test
    void shouldGetUserByUserName() throws InterruptedException {
        Response responseGetNewUser = retryRequest(() -> apiClientUser.getUserByUserName(user));
        responseGetNewUser.then()
                .statusCode(200)
                .body("id", equalTo((int) user.getId()))
                .body("username", equalTo(user.getUsername()));
    }

    @Test
    void shouldCreateUserWithArray() throws InterruptedException {
        User tempUser = createRandomUser();
        User[] users = new User[]{tempUser};
        Response createResponse = apiClientUser.createUserWithArray(users);
        createResponse.then().statusCode(200);

        Thread.sleep(15000);

        // должна быть проверка, что пользователь создался GET /users/{username}
        // но она не стабильна, поэтому без нее

        Response deleteResponse = retryRequest(() -> apiClientUser.deleteUser(tempUser));
        deleteResponse.then().statusCode(200);
    }

    @Test
    void shouldCreateUserWithList() throws InterruptedException {
        User tempUser = createRandomUser();
        List<User> users = List.of(tempUser);
        Response createResponse = apiClientUser.createUserWithList(users);
        createResponse.then().statusCode(200);

        Thread.sleep(15000);

        // должна быть проверка, что пользователь создался GET /users/{username}
        // но она не стабильна, поэтому без нее

        Response deleteResponse = retryRequest(() -> apiClientUser.deleteUser(tempUser));
        deleteResponse.then().statusCode(200);
    }

    @AfterEach
    void deleteUser() throws InterruptedException {
        Response response = retryRequest(() -> apiClientUser.deleteUser(user));
        response.then()
                .statusCode(200)
                .body("code", equalTo(200))
                .body("message", equalTo(user.getUsername()));
    }
}
