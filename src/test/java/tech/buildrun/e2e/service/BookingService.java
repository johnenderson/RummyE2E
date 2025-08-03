package tech.buildrun.e2e.service;

import io.restassured.response.Response;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import tech.buildrun.e2e.configuration.RestConfiguration;
import tech.buildrun.e2e.contract.BookingRequest;

import java.time.LocalDateTime;

@Service
public class BookingService {

    private final RestConfiguration restConfiguration;

    public BookingService(RestConfiguration restConfiguration) {
        this.restConfiguration = restConfiguration;
    }

    public Response book(Long roomId, LocalDateTime startTime, LocalDateTime endTime) {

        var request = new BookingRequest(roomId, startTime, endTime);

        return restConfiguration.givenBackend()
                .body(request)
                .contentType(MediaType.APPLICATION_JSON_VALUE)
                .post("/bookings");
    }
}
