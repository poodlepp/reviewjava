package com.example.reviewjava;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.jayway.jsonpath.JsonPath;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.MediaType;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

@SpringBootTest(
        webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT,
        properties = "spring.docker.compose.enabled=false"
)
@Testcontainers
class ReviewjavaApiIntegrationTest {

    @Container
    static PostgreSQLContainer<?> postgres = new PostgreSQLContainer<>("postgres:17-alpine")
            .withDatabaseName("reviewjava")
            .withUsername("reviewjava")
            .withPassword("reviewjava");

    private static final HttpClient HTTP_CLIENT = HttpClient.newHttpClient();

    @DynamicPropertySource
    static void configureDatasource(DynamicPropertyRegistry registry) {
        registry.add("spring.datasource.url", postgres::getJdbcUrl);
        registry.add("spring.datasource.username", postgres::getUsername);
        registry.add("spring.datasource.password", postgres::getPassword);
    }

    @LocalServerPort
    private int port;

    @Test
    void shouldCreateAndQueryUserAndOrder() throws Exception {
        var createUserResponse = sendJsonPost("/api/users", """
                {
                  "name": "Alice",
                  "email": "alice@example.com"
                }
                """);

        assertEquals(201, createUserResponse.statusCode());
        assertEquals("Alice", JsonPath.read(createUserResponse.body(), "$.name"));
        var userId = JsonPath.read(createUserResponse.body(), "$.id").toString();

        var getUserResponse = sendGet("/api/users/" + userId);
        assertEquals(200, getUserResponse.statusCode());
        assertEquals("alice@example.com", JsonPath.read(getUserResponse.body(), "$.email"));

        var createOrderResponse = sendJsonPost("/api/orders", """
                {
                  "userId": "%s",
                  "description": "Spring Modulith Book",
                  "quantity": 1
                }
                """.formatted(userId));

        assertEquals(201, createOrderResponse.statusCode());
        assertEquals(userId, JsonPath.read(createOrderResponse.body(), "$.userId"));
        var orderId = JsonPath.read(createOrderResponse.body(), "$.id").toString();

        var getOrderResponse = sendGet("/api/orders/" + orderId);
        assertEquals(200, getOrderResponse.statusCode());
        assertEquals("Spring Modulith Book", JsonPath.read(getOrderResponse.body(), "$.description"));
        assertEquals(1, ((Number) JsonPath.read(getOrderResponse.body(), "$.quantity")).intValue());
    }

    private HttpResponse<String> sendJsonPost(String path, String jsonBody) throws Exception {
        var request = HttpRequest.newBuilder(uri(path))
                .header("Content-Type", MediaType.APPLICATION_JSON_VALUE)
                .POST(HttpRequest.BodyPublishers.ofString(jsonBody))
                .build();
        return HTTP_CLIENT.send(request, HttpResponse.BodyHandlers.ofString());
    }

    private HttpResponse<String> sendGet(String path) throws Exception {
        var request = HttpRequest.newBuilder(uri(path))
                .GET()
                .build();
        return HTTP_CLIENT.send(request, HttpResponse.BodyHandlers.ofString());
    }

    private URI uri(String path) {
        return URI.create("http://localhost:" + port + path);
    }
}
