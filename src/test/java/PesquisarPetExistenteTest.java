package test.java;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class PesquisarPetExistenteTest {

    @BeforeAll
    public static void setup() {
        RestAssured.baseURI = "https://petstore.swagger.io/v2";

        RestAssured.enableLoggingOfRequestAndResponseIfValidationFails();
    }

    @Test
    public void pesquisarPetExistente() {
        int petId = 1;

        given()
                .log().uri()
                .log().body()
                .pathParam("petId", petId)
                .contentType(ContentType.JSON)
                .when()
                .get("/pet/{petId}")
                .then()
                .log().status()
                .log().body()
                .statusCode(200)
                .body("id", equalTo(petId));
    }

    @Test
    public void pesquisarPetIdInexistente() {
        int petIdInexistente = 805366;

        given()
                .log().uri()
                .log().body()
                .pathParam("petId", petIdInexistente)
                .contentType(ContentType.JSON)
                .when()
                .get("/pet/{petId}")
                .then()
                .log().status()
                .log().body()
                .statusCode(404);
    }

    @Test
    public void pesquisarPetComIdInvalido() {
        String petIdInvalido = "A";

        given()
                .log().uri()
                .log().body()
                .pathParam("petId", petIdInvalido)
                .contentType(ContentType.JSON)
                .when()
                .get("/pet/{petId}")
                .then()
                .log().status()
                .log().body()
                .statusCode(404);
    }
}
