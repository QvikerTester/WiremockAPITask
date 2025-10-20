package org.example;

import io.restassured.RestAssured;
import org.example.LoggerUtil;
import org.example.wiremock.WireMockClient;
import org.slf4j.Logger;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class UsersEndpointTest {

    private final Logger log = LoggerUtil.getLogger(UsersEndpointTest.class);

    @BeforeClass
    public void setup() {
        RestAssured.baseURI = "http://localhost:8080";
        log.info("RestAssured configured with base URI: {}", RestAssured.baseURI);
    }

    @Test
    public void users_returns_200_after_stubbing() {
        log.info("=== Starting test: users_returns_200_after_stubbing ===");
        WireMockClient.resetAll();
        log.info("Cleared all existing WireMock stubs.");

        WireMockClient.stubUsers200();
        log.info("Stubbed GET /users → 200");

        int statusCode = given().when().get("/users").then().extract().statusCode();
        log.info("Received response status: {}", statusCode);

        assert statusCode == 200 : "Expected status 200, but got " + statusCode;
        log.info("✅ Test passed: /users returned 200");
    }

    @Test
    public void users_returns_500_after_stubbing() {
        log.info("=== Starting test: users_returns_500_after_stubbing ===");
        WireMockClient.resetAll();
        log.info("Cleared all existing WireMock stubs.");

        WireMockClient.stubUsers500();
        log.info("Stubbed GET /users → 500");

        int statusCode = given().when().get("/users").then().extract().statusCode();
        log.info("Received response status: {}", statusCode);

        assert statusCode == 500 : "Expected status 500, but got " + statusCode;
        log.info("✅ Test passed: /users returned 500");
    }
}
