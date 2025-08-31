package com.antonieta.qa;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import org.junit.jupiter.api.BeforeAll;

public abstract class BaseApiTest {

    protected static RequestSpecification withApiKey;
    protected static RequestSpecification noApiKey;

    @BeforeAll
    static void setup() {
        RestAssured.baseURI = System.getProperty("baseUrl", "https://reqres.in");
        String apiKey = System.getProperty("apiKey", "reqres-free-v1");

        withApiKey = new RequestSpecBuilder()
                .log(LogDetail.URI) // log de URI para debug
                .setBaseUri(RestAssured.baseURI)
                .addHeader("x-api-key", apiKey)
                .setContentType(ContentType.JSON)
                .build();

        noApiKey = new RequestSpecBuilder()
                .log(LogDetail.URI)
                .setBaseUri(RestAssured.baseURI)
                .setContentType(ContentType.JSON)
                .build();
    }
}
