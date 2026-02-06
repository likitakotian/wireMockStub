package com.example.tests;

import com.github.tomakehurst.wiremock.WireMockServer;
import com.github.tomakehurst.wiremock.core.WireMockConfiguration;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static com.github.tomakehurst.wiremock.client.WireMock.*;

import io.restassured.RestAssured;

public class LocalhostApiTest {

    private WireMockServer wireMockServer;

    @BeforeClass
    public void setup() {
        wireMockServer = new WireMockServer(WireMockConfiguration.options().port(8080));
        wireMockServer.start();

        wireMockServer.stubFor(get(urlEqualTo("/hello"))
                .willReturn(aResponse().withStatus(200).withBody("Hello World")));

        RestAssured.baseURI = "http://localhost";
        RestAssured.port = 8080;
    }


    @AfterClass
    public void stopWireMock() {
        wireMockServer.stop();
    }

    @Test
    public void testHelloEndpoint() {
        RestAssured.get("/hello")
                .then()
                .statusCode(200);
    }

    @Test
    public void testObjectsEndpoint() {
        RestAssured.get("/objects")
                .then()
                .statusCode(200);
    }

    @Test
    public void testSendFileEndpoint() {
        RestAssured.given()
                .body("dummy content")
                .post("/sendFile")
                .then()
                .statusCode(201);
    }
}
