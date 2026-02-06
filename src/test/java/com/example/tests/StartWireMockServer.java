package com.example.tests;

import com.github.tomakehurst.wiremock.WireMockServer;
import com.github.tomakehurst.wiremock.client.WireMock;
import com.github.tomakehurst.wiremock.client.ResponseDefinitionBuilder;
import com.github.tomakehurst.wiremock.core.WireMockConfiguration;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.AfterClass;

import static com.github.tomakehurst.wiremock.client.WireMock.*;

public class StartWireMockServer {

    private static final int PORT = 8080;
    private WireMockServer wireMockServer;

    @BeforeClass
    public void startServer() {
        System.out.println("Starting WireMock server on port " + PORT);
        wireMockServer = new WireMockServer(WireMockConfiguration.options().port(PORT));
        wireMockServer.start();

        WireMock.configureFor("localhost", PORT);

        // Stub: /api/v1/hello
        stubFor(get("/api/v1/hello").willReturn(
                aResponse()
                        .withStatus(200)
                        .withHeader("Content-Type", "application/json")
                        .withBody("{\"message\": \"Hello, World!\"}")
        ));

        // Stub: /sendfile
        stubFor(get("/sendfile").willReturn(
                aResponse()
                        .withStatus(200)
                        .withHeader("Content-Type", "text/plain")
                        .withBody("your file content here")
        ));

        // Stub: /objects
        stubFor(get("/objects").willReturn(
                aResponse()
                        .withStatus(200)
                        .withHeader("Content-Type", "application/json")
                        .withBody("[{\"id\":1,\"name\":\"Object1\"},{\"id\":2,\"name\":\"Object2\"}]")
        ));
    }

    @AfterClass
    public void stopServer() {
        if (wireMockServer != null) {
            wireMockServer.stop();
            System.out.println("WireMock server stopped.");
        }
    }
}
