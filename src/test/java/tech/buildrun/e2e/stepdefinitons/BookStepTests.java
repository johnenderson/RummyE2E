package tech.buildrun.e2e.stepdefinitons;

import io.cucumber.java.pt.E;
import io.cucumber.java.pt.Então;
import io.cucumber.java.pt.Quando;
import io.restassured.response.Response;
import org.springframework.http.HttpStatus;
import tech.buildrun.e2e.configuration.RestConfiguration;
import tech.buildrun.e2e.configuration.ScenarioContext;
import tech.buildrun.e2e.service.BookingService;

import java.time.LocalDateTime;

public class BookStepTests {

    private final ScenarioContext scenarioContext;
    private final RestConfiguration restConfiguration;
    private final BookingService bookingService;

    public BookStepTests(ScenarioContext scenarioContext,
                         RestConfiguration restConfiguration,
                         BookingService bookingService) {
        this.scenarioContext = scenarioContext;
        this.restConfiguration = restConfiguration;
        this.bookingService = bookingService;
    }

    @E("que a sala não possui reservas para hoje")
    public void queASalaNãoPossuiReservasParaHoje() {

        var roomId = scenarioContext.get("roomId", Long.class);

        restConfiguration.givenBackend()
                .queryParam("room_id", roomId)
                .delete("/test-utils/bookings")
                .then()
                .statusCode(204);
    }

    @Quando("eu reservar a sala por uma hora a partir de agora")
    @E("que um usuário reserva a sala para uma hora a partir de agora")
    public void euReservarASalaPorUmaHoraAPartirDeAgora() {

        var roomId = scenarioContext.get("roomId", Long.class);
        var startTime = LocalDateTime.now().plusHours(1);
        var endTime = startTime.plusHours(1);

        var response = bookingService.book(roomId, startTime, endTime);
        scenarioContext.put("response", response);
    }

    @Então("a sala deve ser reservada com sucesso")
    public void aSalaDeveSerReservadaComSucesso() {
        Response response = scenarioContext.get("response", Response.class);

        response.then()
                .statusCode(HttpStatus.OK.value());
    }

    @Então("a reserva deve entrar em conflito")
    public void aReservaDeveEntrarEmConflito() {

        var response = scenarioContext.get("response", Response.class);

        response
                .then()
                .statusCode(HttpStatus.CONFLICT.value());
    }

    @E("que eu obtenha o número da reserva")
    public void queEuObtenhaONúmeroDaReserva() {

        var response = scenarioContext.get("response", Response.class);

        var bookNumber = response.body().jsonPath().getLong("id");

        scenarioContext.put("bookNumber", bookNumber);
    }

    @E("que eu reservo a sala para agora")
    public void queEuReservoASalaParaAgora() {

        var roomId = scenarioContext.get("roomId", Long.class);

        var startTime = LocalDateTime.now().plusSeconds(3);
        var endTime = startTime.plusHours(1);

        var response = bookingService.book(roomId, startTime, endTime);

        scenarioContext.put("response", response);
    }

    @Então("a sala não pode ser cancelada")
    public void aSalaNãoPodeSerCancelada() {

        var response = scenarioContext.get("response", Response.class);

        response.then()
                .statusCode(HttpStatus.UNPROCESSABLE_ENTITY.value());
    }
}
