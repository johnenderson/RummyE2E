package tech.buildrun.e2e.configuration;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class PropertiesConfiguration {

    @Value("${backend.url}")
    private String backendUrl;

    public String getBackendUrl() {
        return backendUrl;
    }
}
