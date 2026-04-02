package com.discovery.gateway.config;

import org.junit.jupiter.api.Test;
import org.springframework.web.client.RestClient;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class GatewayRestClientConfigTest {

    @Test
    void restClientBeanShouldBeCreated() {
        RestClient.Builder mockBuilder = mock(RestClient.Builder.class);
        RestClient mockRestClient = mock(RestClient.class);
        when(mockBuilder.build()).thenReturn(mockRestClient);

        GatewayRestClientConfig config = new GatewayRestClientConfig();

        RestClient restClient = config.restClient(mockBuilder);

        assertNotNull(restClient, "RestClient bean should be initialized");
    }
}
