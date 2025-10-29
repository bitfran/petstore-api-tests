package test.java;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class CriarOrdemTest {

    @BeforeAll
    public static void setup() {
        RestAssured.baseURI = "https://petstore.swagger.io/v2";
    }

    @Test
    public void deveCadastrarOrdemComSucesso() {
        String dataAgora = ZonedDateTime.now().format(DateTimeFormatter.ISO_INSTANT);

        String body = "{\n" +
                "  \"id\": 803,\n" +
                "  \"petId\": 1,\n" +
                "  \"quantity\": 1,\n" +
                "  \"shipDate\": \"" + dataAgora + "\",\n" +
                "  \"status\": \"placed\",\n" +
                "  \"complete\": true\n" +
                "}";

        given()
                .log().all()
                .contentType(ContentType.JSON)
                .body(body)
                .when()
                .post("/store/order")
                .then()
                .log().all()
                .statusCode(200)
                .body("id", equalTo(803))
                .body("petId", equalTo(1))
                .body("quantity", equalTo(1))
                .body("status", equalTo("placed"))
                .body("complete", equalTo(true));
    }

    @Test
    public void cadastroSemPetId() {
        String dataAgora = ZonedDateTime.now().format(DateTimeFormatter.ISO_INSTANT);

        String body = "{\n" +
                "  \"id\": 804,\n" +
                "  \"quantity\": 1,\n" +
                "  \"shipDate\": \"" + dataAgora + "\",\n" +
                "  \"status\": \"placed\",\n" +
                "  \"complete\": true\n" +
                "}";

        given()
                .log().all()
                .contentType(ContentType.JSON)
                .body(body)
                .when()
                .post("/store/order")
                .then()
                .log().all()
                .statusCode(200); // A API não tem validação de dados obrigatórios, entãos sempre retorna 200
    }

    @Test
    public void cadastroComQuantidadeZero() {
        String dataAgora = ZonedDateTime.now().format(DateTimeFormatter.ISO_INSTANT);

        String body = "{\n" +
                "  \"id\": 805,\n" +
                "  \"petId\": 1,\n" +
                "  \"quantity\": 0,\n" +
                "  \"shipDate\": \"" + dataAgora + "\",\n" +
                "  \"status\": \"placed\",\n" +
                "  \"complete\": true\n" +
                "}";

        given()
                .log().all()
                .contentType(ContentType.JSON)
                .body(body)
                .when()
                .post("/store/order")
                .then()
                .log().all()
                .statusCode(200); //A API não tem validação de quantidade, entãos sempre retorna 200
    }

    @Test
    public void cadastroSemId() {
        String dataAgora = ZonedDateTime.now().format(DateTimeFormatter.ISO_INSTANT);

        String body = "{\n" +
                "  \"petId\": 1,\n" +
                "  \"quantity\": 1,\n" +
                "  \"shipDate\": \"" + dataAgora + "\",\n" +
                "  \"status\": \"placed\",\n" +
                "  \"complete\": true\n" +
                "}";

        given()
                .log().all()
                .contentType(ContentType.JSON)
                .body(body)
                .when()
                .post("/store/order")
                .then()
                .log().all()
                .statusCode(200); //A API não tem validação de ID, entãos sempre retorna 200
    }
}
