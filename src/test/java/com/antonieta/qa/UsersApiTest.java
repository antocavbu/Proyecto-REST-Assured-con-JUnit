package com.antonieta.qa;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class UsersApiTest extends BaseApiTest {

    @Test
    @DisplayName("GET /api/users?page=1 → 200 y data no vacía")
    void listUsers_ok() {
        given().spec(withApiKey)
                .queryParam("page", 1)
        .when()
                .get("/api/users")
        .then()
                .statusCode(200)
                .contentType("application/json")
                .time(lessThan(2000L))
                .body("data", notNullValue())
                .body("data.size()", greaterThan(0));
    }

    @Test
    @DisplayName("GET /api/users/{id} → 200 con email válido")
    void getUser_ok() {
        given().spec(withApiKey)
        .when()
                .get("/api/users/{id}", 2)
        .then()
                .statusCode(200)
                .contentType("application/json")
                .body("data.id", is(2))
                .body("data.email", containsString("@"));
    }

    @Test
    @DisplayName("GET /api/users/{id} (no existe) → 404")
    void getUser_notFound() {
        given().spec(withApiKey)
        .when()
                .get("/api/users/{id}", 23)
        .then()
                .statusCode(404);
    }

    @Test
    @DisplayName("POST /api/users → 201 crea usuario")
    void createUser_created() {
        String body = "{ \"name\": \"morpheus\", \"job\": \"leader\" }";

        given().spec(withApiKey)
                .body(body)
        .when()
                .post("/api/users")
        .then()
                .statusCode(201)
                .contentType("application/json")
                .body("name", equalTo("morpheus"))
                .body("job", equalTo("leader"))
                .body("id", not(isEmptyString()));
    }

    @Test
    @DisplayName("PUT /api/users/{id} → 200 actualiza usuario")
    void updateUser_put_ok() {
        String body = "{ \"name\": \"neo\", \"job\": \"the one\" }";

        given().spec(withApiKey)
                .body(body)
        .when()
                .put("/api/users/{id}", 2)
        .then()
                .statusCode(200)
                .contentType("application/json")
                .body("name", equalTo("neo"))
                .body("job", equalTo("the one"))
                .body("updatedAt", notNullValue());
    }

    @Test
    @DisplayName("PATCH /api/users/{id} → 200 actualiza parcialmente")
    void updateUser_patch_ok() {
        String body = "{ \"job\": \"chosen one\" }";

        given().spec(withApiKey)
                .body(body)
        .when()
                .patch("/api/users/{id}", 2)
        .then()
                .statusCode(200)
                .contentType("application/json")
                .body("job", equalTo("chosen one"))
                .body("updatedAt", notNullValue());
    }

    @Test
    @DisplayName("DELETE /api/users/{id} → 204 sin cuerpo")
    void deleteUser_noContent() {
        given().spec(withApiKey)
        .when()
                .delete("/api/users/{id}", 2)
        .then()
                .statusCode(204)
                .body(is(emptyOrNullString()));
    }
}
