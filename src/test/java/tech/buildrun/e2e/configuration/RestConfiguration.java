package tech.buildrun.e2e.configuration;

import io.restassured.RestAssured;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.specification.RequestSpecification;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class RestConfiguration {

    private final PropertiesConfiguration propertiesConfiguration;

    public RestConfiguration(PropertiesConfiguration propertiesConfiguration) {
        this.propertiesConfiguration = propertiesConfiguration;
    }

    public RequestSpecification givenBackend() {
        return RestAssured.given()
                .baseUri(propertiesConfiguration.getBackendUrl())
                .filters(List.of(new RequestLoggingFilter(), new ResponseLoggingFilter()));
    }
}
