package tech.buildrun.e2e.stepdefinitons;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.cucumber.java.pt.Dado;
import io.restassured.common.mapper.TypeRef;
import io.restassured.response.Response;
import org.springframework.http.MediaType;
import tech.buildrun.e2e.configuration.RestConfiguration;
import tech.buildrun.e2e.configuration.ScenarioContext;
import tech.buildrun.e2e.contract.Room;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class RoomStepsTest {

    private final ScenarioContext scenarioContext;
    private final RestConfiguration restConfiguration;

    public RoomStepsTest(ScenarioContext scenarioContext, RestConfiguration restConfiguration) {
        this.scenarioContext = scenarioContext;
        this.restConfiguration = restConfiguration;
    }

    @When("I list all the rooms")
    public void iListAllTheRooms() {
        var response = restConfiguration.givenBackend()
                .contentType(MediaType.APPLICATION_JSON_VALUE)
                .get("/rooms");
        scenarioContext.put("response", response);
    }

    @Then("I detect that the room {string} exists")
    public void iDetectThatTheRoomNameExists(String name) {
        var response = scenarioContext.get("response", Response.class);

        var rooms = response.then()
                .statusCode(200)
                .extract()
                .as(new TypeRef<List<Room>>() {
                });

        assertTrue(rooms.stream().anyMatch(r -> r.name().equalsIgnoreCase(name)));
    }


    @Dado("que a sala {string} existe")
    public void queASalaExiste(String roomName) {

        // 1. get /rooms
        var rooms = restConfiguration.givenBackend()
                .contentType(MediaType.APPLICATION_JSON_VALUE)
                .get("/rooms")
                .then()
                .statusCode(200)
                .extract()
                .as(new TypeRef<List<Room>>() {});

        // 2. verificar a existencia
        Optional<Room> room = rooms.stream()
                .filter(r -> r.name().equalsIgnoreCase(roomName))
                .findFirst();

        assertTrue(room.isPresent());
        scenarioContext.put("roomId", room.get().id());
    }

}
