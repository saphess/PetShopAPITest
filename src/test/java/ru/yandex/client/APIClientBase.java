package ru.yandex.client;

import io.restassured.specification.RequestSpecification;

public class APIClientBase {
    private final RequestSpecification spec;

    public APIClientBase(RequestSpecification spec) {
        this.spec = spec;
    }
}
