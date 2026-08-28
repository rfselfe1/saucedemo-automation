package com.saucedemo.tests.api;

import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public final class ApiClient {

    private final String baseUrl;

    public ApiClient(String baseUrl) {
        this.baseUrl = baseUrl;
    }

    public Response get(String endpoint) {

        return given()
                .baseUri(baseUrl)
                .when()
                .get(endpoint);
    }
}