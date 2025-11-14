package ru.yandex.tests;

import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import lombok.Getter;
import ru.yandex.client.APIClientBase;
import ru.yandex.client.APIClientPet;
import ru.yandex.client.APIClientShop;
import ru.yandex.client.ApiClientUser;

public abstract class APITestBase {
    @Getter
    protected final RequestSpecification spec;
    protected final APIClientPet apiClientPet;
    protected final APIClientShop apiClientShop;
    protected final ApiClientUser apiClientUser;

    public APITestBase() {
        this.spec = new RequestSpecBuilder()
                .setBaseUri("https://petstore.swagger.io/v2")
                .setAccept(ContentType.JSON)
                .setContentType(ContentType.JSON)
                .addFilter(new AllureRestAssured())
                .build();

        this.apiClientPet = new APIClientPet(spec);
        this.apiClientShop = new APIClientShop(spec);
        this.apiClientUser = new ApiClientUser(spec);
    }

}
