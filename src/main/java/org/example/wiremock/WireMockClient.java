package org.example.wiremock;

import com.github.tomakehurst.wiremock.client.WireMock;

import static com.github.tomakehurst.wiremock.client.WireMock.*;

public class WireMockClient {
    private static boolean configured = false;

    private static void ensureConfigured() {
        if (!configured) {
            WireMock.configureFor("localhost", 8080); // WireMock Docker port
            configured = true;
        }
    }

    /** Clear all stubs */
    public static void resetAll() {
        ensureConfigured();
        WireMock.reset();
    }

    /** GET /users -> 200 with JSON */
    public static void stubUsers200() {
        ensureConfigured();
        stubFor(get(urlEqualTo("/users"))
            .willReturn(aResponse()
                .withStatus(200)
                .withHeader("Content-Type", "application/json")
                .withBody("{\"status\":\"ok\",\"users\":[{\"id\":1,\"name\":\"Alice\"}]}")));
    }

    /** GET /users -> 500 with JSON */
    public static void stubUsers500() {
        ensureConfigured();
        stubFor(get(urlEqualTo("/users"))
            .willReturn(aResponse()
                .withStatus(500)
                .withHeader("Content-Type", "application/json")
                .withBody("{\"error\":\"internal\"}")));
    }
}
