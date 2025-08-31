package com.antonieta.qa;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class AuthApiTest extends BaseApiTest {

    @Test
    @DisplayName("POST /api/register → 200 devuelve token")
    void register_ok() {
        String body = "{ \"email\": \"eve.holt@reqres.in\", \"password\": \"pistol\" }";

        given().spec(withApiKey)
                .body(body)
        .when()
                .post("/api/register")
        .then()
                .statusCode(200)
                .contentType("application/json")
                .body("id", notNullValue())
                .body("token", not(isEmptyString()));
    }

    @Test
    @DisplayName("POST /api/register (missing password) → 400")
    void register_missingPassword_400() {
        String body = "{ \"email\": \"sydney@fife\" }";

        given().spec(withApiKey)
                .body(body)
        .when()
                .post("/api/register")
        .then()
                .statusCode(400)
                .contentType("application/json")
                .body("error", not(isEmptyString()));
    }

    @Test
    @DisplayName("POST /api/login → 200 devuelve token")
    void login_ok() {
        String body = "{ \"email\": \"eve.holt@reqres.in\", \"password\": \"cityslicka\" }";

        given().spec(withApiKey)
                .body(body)
        .when()
                .post("/api/login")
        .then()
                .statusCode(200)
                .contentType("application/json")
                .body("token", not(isEmptyString()));
    }

    @Test
    @DisplayName("POST /api/login (missing password) → 400")
    void login_missingPassword_400() {
        String body = "{ \"email\": \"peter@klaven\" }";

        given().spec(withApiKey)
                .body(body)
        .when()
                .post("/api/login")
        .then()
                .statusCode(400)
                .contentType("application/json")
                .body("error", not(isEmptyString()));
    }
}
