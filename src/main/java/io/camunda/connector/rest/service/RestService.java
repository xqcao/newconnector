package io.camunda.connector.rest.service;

import io.camunda.connector.rest.dto.RestRequest;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.Map;

public class RestService {

    private final HttpClient httpClient;

    public RestService() {
        this.httpClient = HttpClient.newBuilder().build();
    }

    public Object execute(RestRequest request) throws IOException, InterruptedException {
        HttpRequest.Builder builder = HttpRequest.newBuilder()
                .uri(URI.create(request.getUrl()))
                .method(request.getMethod(), request.getBody() != null ?
                        HttpRequest.BodyPublishers.ofString(request.getBody().toString()) :
                        HttpRequest.BodyPublishers.noBody());

        if (request.getHeaders() != null) {
            for (Map.Entry<String, String> header : request.getHeaders().entrySet()) {
                builder.header(header.getKey(), header.getValue());
            }
        }

        if (request.getAuthentication() != null) {
            RestRequest.Authentication auth = request.getAuthentication();
            if ("basic".equals(auth.getType())) {
                String credentials = auth.getUsername() + ":" + auth.getPassword();
                builder.header("Authorization", "Basic " + java.util.Base64.getEncoder().encodeToString(credentials.getBytes()));
            } else if ("bearer".equals(auth.getType())) {
                builder.header("Authorization", "Bearer " + auth.getBearerToken());
            } else if ("apiKey".equals(auth.getType())) {
                builder.header("X-API-Key", auth.getApiKey());
            }
        }

        if (request.getTimeout() != null) {
            builder.timeout(Duration.ofMillis(request.getTimeout()));
        }

        HttpRequest httpRequest = builder.build();
        HttpResponse<String> response = httpClient.send(httpRequest, HttpResponse.BodyHandlers.ofString());

        // For simplicity, return the response body
        return response.body();
    }
}