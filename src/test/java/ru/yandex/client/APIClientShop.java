package ru.yandex.client;

import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import ru.yandex.models.Order;

import static io.restassured.RestAssured.given;

public class APIClientShop extends APIClientBase {
    private final RequestSpecification spec;

    public APIClientShop(RequestSpecification spec) {
        super(spec);
        this.spec = spec;
    }

    public Response getInventory() {
        return given()
                .spec(spec)
                .when().get("/store/inventory");
    }

    public Response addOrder(Order order) {
        return given()
                .spec(spec)
                .body(order)
                .when().post("/store/order");
    }

    public Response findOrderById(Order order) {
        return given()
                .spec(spec)
                .pathParam("orderId", order.getId())
                .when().get("/store/order/{orderId}");
    }

    public Response deleteOrder(Order order) {
        return given()
                .spec(spec)
                .pathParam("orderId", order.getId())
                .when().delete("/store/order/{orderId}");
    }
}
