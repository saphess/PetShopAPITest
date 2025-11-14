package ru.yandex.tests;

import io.restassured.response.Response;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ru.yandex.models.Order;
import ru.yandex.models.Pet;

import static org.hamcrest.Matchers.equalTo;
import static ru.yandex.utils.CreateModels.createRandomOrder;
import static ru.yandex.utils.CreateModels.createRandomPet;
import static ru.yandex.utils.RetryRequest.retryRequest;

public class TestShop extends APITestBase{
    Pet pet;
    Order order;

    @BeforeEach
    void setUp() throws InterruptedException {
        pet = createRandomPet();
        order = createRandomOrder(pet.getId(),false);

        Response response = apiClientShop.addOrder(order);
        response.then().statusCode(200);

        long createdId = response.jsonPath().getLong("id");
        order.setId(createdId);

        Thread.sleep(20000);
    }

    // тест стабильно падает, тк сервер не ожидаемо сбрасывает предыдущие значения
    @Test
    void shouldInventoryTakeAway() throws InterruptedException {
        Pet newPet = createRandomPet();
        String status = newPet.getStatus();

        Response firstInventory = retryRequest(() -> apiClientShop.getInventory());
        firstInventory.then().statusCode(200);
        int start = firstInventory.jsonPath().getInt(status);

        Response addPenResponse = retryRequest(() -> apiClientPet.AddNewPetResponse(newPet));
        addPenResponse.then().statusCode(200);
        Thread.sleep(15000);

        Response lastInventory = retryRequest(() -> apiClientShop.getInventory());
        lastInventory.then().statusCode(200);
        int end = lastInventory.jsonPath().getInt(status);

        int expected = 1;
        int actual = end - start;
        Assertions.assertEquals(expected, actual);
    }

    // тест аналогично падает, тк не гарантировано возвращает нужное значение
    @Test
    void shouldFindByOrderId() throws InterruptedException {
        Response response = retryRequest(() -> apiClientShop.findOrderById(order));
        response.then()
                .statusCode(200)
                .body("id", equalTo((int) order.getId()))
                .body("petId", equalTo((int) order.getPetId()))
                .body("quantity", equalTo(order.getQuantity()))
                .body("shipDate", equalTo(order.getShipDate()))
                .body("status", equalTo(order.getStatus()))
                .body("complete", equalTo(order.getComplete()));
        }

    @AfterEach
    void deleteOrder() throws InterruptedException {
        Response response = retryRequest(() -> apiClientShop.deleteOrder(order));
        response.then()
                .statusCode(200)
                .body("code", equalTo(200))
                .body("message", equalTo((String.valueOf((int) order.getId()))));
    }

}
