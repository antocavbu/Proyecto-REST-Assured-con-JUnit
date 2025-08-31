package com.antonieta.qa;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class ApiKeyBehaviorTest extends BaseApiTest {

    @Test
    @DisplayName("GET /api/users sin API key — REAL Reqres devuelve 200")
    void missingApiKey_real_reqres_200() {
        given().spec(noApiKey)
                .queryParam("page", 1)
        .when()
                .get("/api/users")
        .then()
                .statusCode(200)
                .contentType("application/json")
                .body("data", notNullValue());
    }

    @Test
    @DisplayName("GET /api/users con API key — También funciona (espera 200)")
    void withApiKey_works_200() {
        given().spec(withApiKey)
                .queryParam("page", 1)
        .when()
                .get("/api/users")
        .then()
                .statusCode(200)
                .contentType("application/json")
                .body("data", notNullValue());
    }
}
