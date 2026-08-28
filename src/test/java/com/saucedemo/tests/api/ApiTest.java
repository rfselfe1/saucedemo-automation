package com.saucedemo.tests.api;

import com.saucedemo.config.ConfigManager;

import io.restassured.response.Response;

import org.testng.Assert;
import org.testng.annotations.Test;

public final class ApiTest {

    @Test
    public void getUsersShouldReturn200() {

        ApiClient api = new ApiClient(
                ConfigManager.get("apiBaseUrl")
        );

        Response response = api.get(
                "/users?page=2"
        );

        System.out.println(
                "Status code: "
                        + response.statusCode()
        );

        System.out.println(
                response.asPrettyString()
        );

        Assert.assertEquals(
                response.statusCode(),
                200
        );
    }
}