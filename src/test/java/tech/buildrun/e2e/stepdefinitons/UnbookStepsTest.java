package tech.buildrun.e2e.stepdefinitons;

import io.cucumber.java.pt.E;
import io.cucumber.java.pt.Então;
import io.cucumber.java.pt.Quando;
import io.restassured.response.Response;
import org.springframework.http.HttpStatus;
import tech.buildrun.e2e.configuration.RestConfiguration;
import tech.buildrun.e2e.configuration.ScenarioContext;

public class UnbookStepsTest {

    private final ScenarioContext scenarioContext;
    private final RestConfiguration restConfiguration;

    public UnbookStepsTest(ScenarioContext scenarioContext, RestConfiguration restConfiguration) {
        this.scenarioContext = scenarioContext;
        this.restConfiguration = restConfiguration;
    }

    @Quando("eu tento cancelar a reserva da sala")
    public void euTentoCancelarAReservaDaSala() {
        var bookNumber = scenarioContext.get("bookNumber", Long.class);

        Response response = restConfiguration.givenBackend()
                .pathParam("bookNumber", bookNumber)
                .delete("/bookings/{bookNumber}");

        scenarioContext.put("response", response);
    }

    @Então("a sala deve ser cancelada com sucesso")
    public void aSalaDeveSerCanceladaComSucesso() {

        var response = scenarioContext.get("response", Response.class);

        response.then().assertThat().statusCode(HttpStatus.OK.value());
     }

    @E("que o horário da reserva já tenha passado")
    public void queOHorárioDaReservaJáTenhaPassado() throws InterruptedException {
        Thread.sleep(5000);
    }
}
