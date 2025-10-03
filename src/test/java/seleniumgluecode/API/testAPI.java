package seleniumgluecode.API;

import cucumber.api.DataTable;
import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;
import io.restassured.response.Response;
import org.junit.Assert;

import java.util.List;
import java.util.Map;

import static io.restassured.RestAssured.given;

public class testAPI {

    private Response response;
    private String userId;
    private String name;
    private String job;

    @Given("^Se realiza el envio de una solicitud POST al endpoint \"([^\"]*)\" con los datos:$")
    public void se_realiza_el_envio_de_una_solicitud_POST_al_endpoint_con_los_datos(String endpoint, DataTable dataTable) throws Throwable {
        List<Map<String, String>> dataList = dataTable.asMaps(String.class, String.class);
        Map<String, String> data = dataList.get(0);
        name = data.get("name");
        job = data.get("job");

        response = given()
                .header("Content-Type", "application/json")
                .header("x-api-key", "reqres-free-v1")
                .body("{\"name\":\"" + name + "\", \"job\":\"" + job + "\"}")
                .when()
                .post("https://reqres.in/api" + endpoint);

    }

    @Then("^Se valida la respuesta y debe tener el código de estado (\\d+)$")
    public void se_valida_la_respuesta_y_debe_tener_el_código_de_estado(int statusCode) throws Throwable {
            Assert.assertEquals(statusCode, response.getStatusCode());

    }

    @Then("^extraigo el ID del usuario creado$")
    public void extraigo_el_ID_del_usuario_creado() throws Throwable {
        userId = response.jsonPath().getString("id");
        Assert.assertNotNull(userId);
        System.out.println("Usuario creado con ID: " + userId);


    }

    @When("^se realiza el envío una solicitud GET al endpoint \"([^\"]*)\"$")
    public void se_realiza_el_envío_una_solicitud_GET_al_endpoint(String endpoint) throws Throwable {
        response = given()
                .header("Content-Type", "application/json")
                .header("x-api-key", "reqres-free-v1")
                .get("https://reqres.in/api/users/" + userId);

    }

    @Then("^se valida respuesta debe tener el código de estado (\\d+)$")
    public void se_valida_respuesta_debe_tener_el_código_de_estado(int statusCode) throws Throwable {
        Assert.assertEquals(statusCode, response.getStatusCode());
    }

}
