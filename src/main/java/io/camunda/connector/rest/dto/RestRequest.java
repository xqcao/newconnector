package io.camunda.connector.rest.dto;

import io.camunda.connector.generator.java.annotation.TemplateProperty;
import java.util.HashMap;
import java.util.Map;

public class RestRequest {

    @TemplateProperty(group = "default", label = "URL", description = "The URL to send the request to")
    private String url;
    @TemplateProperty(group = "default", label = "Method", description = "HTTP method (GET, POST, etc.)")
    private String method;
    @TemplateProperty(group = "default", label = "Headers", description = "HTTP headers as key-value pairs")
    private Map<String, String> headers;
    @TemplateProperty(group = "default", label = "Body", description = "Request body", optional = true)
    private Object body;
    @TemplateProperty(group = "default", label = "Timeout", description = "Request timeout in milliseconds", optional = true)
    private Integer timeout;
    @TemplateProperty(group = "default", label = "Authentication", description = "Authentication details")
    private Authentication authentication;
    @TemplateProperty(group = "default", label = "Retry Config", description = "Retry configuration", optional = true)
    private RetryConfig retryConfig;

    public RestRequest() {
        this.method = "GET";
        this.headers = new HashMap<>();
    }

    public static class Authentication {
        @TemplateProperty(label = "Type", description = "Authentication type")
        private String type;
        @TemplateProperty(label = "Username", description = "Username for basic auth")
        private String username;
        @TemplateProperty(label = "Password", description = "Password for basic auth")
        private String password;
        @TemplateProperty(label = "API Key", description = "API key for auth")
        private String apiKey;
        @TemplateProperty(label = "Bearer Token", description = "Bearer token for auth")
        private String bearerToken;

        public Authentication() {}

        public String getType() {
            return type;
        }

        public void setType(String type) {
            this.type = type;
        }

        public String getUsername() {
            return username;
        }

        public void setUsername(String username) {
            this.username = username;
        }

        public String getPassword() {
            return password;
        }

        public void setPassword(String password) {
            this.password = password;
        }

        public String getApiKey() {
            return apiKey;
        }

        public void setApiKey(String apiKey) {
            this.apiKey = apiKey;
        }

        public String getBearerToken() {
            return bearerToken;
        }

        public void setBearerToken(String bearerToken) {
            this.bearerToken = bearerToken;
        }
    }

    public static class RetryConfig {
        @TemplateProperty(label = "Max Retries", description = "Maximum number of retries")
        private int maxRetries;
        @TemplateProperty(label = "Retry Delay (ms)", description = "Delay between retries in milliseconds")
        private long retryDelayMillis;
        @TemplateProperty(label = "Backoff Multiplier", description = "Multiplier for exponential backoff")
        private int backoffMultiplier;

        public RetryConfig() {
            this.maxRetries = 3;
            this.retryDelayMillis = 1000;
            this.backoffMultiplier = 2;
        }

        public int getMaxRetries() {
            return maxRetries;
        }

        public void setMaxRetries(int maxRetries) {
            this.maxRetries = maxRetries;
        }

        public long getRetryDelayMillis() {
            return retryDelayMillis;
        }

        public void setRetryDelayMillis(long retryDelayMillis) {
            this.retryDelayMillis = retryDelayMillis;
        }

        public int getBackoffMultiplier() {
            return backoffMultiplier;
        }

        public void setBackoffMultiplier(int backoffMultiplier) {
            this.backoffMultiplier = backoffMultiplier;
        }
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String getMethod() {
        return method;
    }

    public void setMethod(String method) {
        this.method = method;
    }

    public Map<String, String> getHeaders() {
        return headers;
    }

    public void setHeaders(Map<String, String> headers) {
        this.headers = headers;
    }

    public Object getBody() {
        return body;
    }

    public void setBody(Object body) {
        this.body = body;
    }

    public Integer getTimeout() {
        return timeout;
    }

    public void setTimeout(Integer timeout) {
        this.timeout = timeout;
    }

    public Authentication getAuthentication() {
        return authentication;
    }

    public void setAuthentication(Authentication authentication) {
        this.authentication = authentication;
    }

    public RetryConfig getRetryConfig() {
        return retryConfig;
    }

    public void setRetryConfig(RetryConfig retryConfig) {
        this.retryConfig = retryConfig;
    }
}