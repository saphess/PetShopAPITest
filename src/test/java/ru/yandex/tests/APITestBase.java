package ru.yandex.tests;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import lombok.Getter;
import ru.yandex.client.APIClient;

public abstract class APITestBase {
    @Getter
    protected final RequestSpecification spec;
    protected final APIClient apiClient;

    public APITestBase() {
        this.spec = new RequestSpecBuilder()
                .setBaseUri("https://petstore.swagger.io/v2")
                .setAccept(ContentType.JSON)
                .setContentType(ContentType.JSON)
                .build();

        this.apiClient = new APIClient(spec);
    }

}
