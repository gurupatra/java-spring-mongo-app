package com.prag.sample.controller;

import com.prag.sample.Application;
import com.prag.sample.model.Customer;
import org.json.JSONException;
import org.junit.jupiter.api.Test;
import org.skyscreamer.jsonassert.JSONAssert;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.web.server.LocalServerPort;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;


@SpringBootTest(classes = Application.class, webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class CustomerDomainControllerIntegrationTest {

    @LocalServerPort
    private int port;
    TestRestTemplate restTemplate= new TestRestTemplate();
    HttpHeaders httpHeaders= new HttpHeaders();

    @Test
    public void testGetCustomers() throws JSONException {
        HttpEntity httpEntity = new HttpEntity(null, httpHeaders);
        ResponseEntity response = restTemplate.exchange(createUrlWithPort("/customers"), HttpMethod.GET, httpEntity, String.class);
        String expected = "";
        JSONAssert.assertEquals(expected, response.getBody().toString(), false);
    }

    @Test
    public void testPostCustomer() throws JSONException {
        Customer customer = new Customer();
        customer.setId("CST-01-001");
        customer.setEmail("xyz@email.com");
        customer.setName("XYZ");

        HttpEntity httpEntity = new HttpEntity(customer, httpHeaders);
        ResponseEntity response = restTemplate.exchange(createUrlWithPort("/customers"), HttpMethod.POST, httpEntity, String.class);
        String expected = "";
        JSONAssert.assertEquals(expected, response.getBody().toString(), false);
    }

    private void testRes4j(){
        RetryConfig config = RetryConfig.custom()
                .maxAttempts(2)
                .waitDuration(Duration.ofMillis(100))
                .retryOnResult(response -> response.getStatus() == 500)
                .retryOnException(e -> e instanceof WebServiceException)
                .retryExceptions(IOException.class, TimeoutException.class)
                .ignoreExceptions(BusinessException.class, OtherBusinessException.class)
                .build();

// Create a RetryRegistry with a custom global configuration
        RetryRegistry registry = RetryRegistry.of(config);
    }

    private String createUrlWithPort(String uri) {
        return "http://localhost:" + port + uri;
    }
}
