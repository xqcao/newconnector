package io.camunda.connector.rest;

import io.camunda.connector.api.annotation.OutboundConnector;
import io.camunda.connector.api.outbound.OutboundConnectorContext;
import io.camunda.connector.api.outbound.OutboundConnectorFunction;
import io.camunda.connector.generator.java.annotation.ElementTemplate;
import io.camunda.connector.rest.dto.RestRequest;
import io.camunda.connector.rest.service.RestService;

@ElementTemplate(id = "io.camunda.connector:rest-connector:1", name = "REST Connector", version = 1, description = "High-performance REST API connector for Camunda 8.8")
@OutboundConnector(
    name = "REST Connector",
    type = "io.camunda.connector:rest-connector:1"
)
public class RestConnector implements OutboundConnectorFunction {

    private final RestService restService;

    public RestConnector() {
        this.restService = new RestService();
    }

    @Override
    public Object execute(OutboundConnectorContext context) throws Exception {
        RestRequest request = context.bindVariables(RestRequest.class);
        return restService.execute(request);
    }
}