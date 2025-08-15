package com.example.tests.api;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class UserApiTest {

    @Test
    public void testGetUsers() {
        Response response = RestAssured.get("https://jsonplaceholder.typicode.com/users");
        Assert.assertEquals(response.statusCode(), 200);
        Assert.assertTrue(response.body().asString().contains("Leanne Graham"));
    }
}
