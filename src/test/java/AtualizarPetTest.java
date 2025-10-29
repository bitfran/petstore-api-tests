package test.java;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.Map;
import java.util.HashMap;

import static io.restassured.RestAssured.given;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;

public class AtualizarPetTest {

    @BeforeAll
    public static void setup() {
        RestAssured.baseURI = "https://petstore.swagger.io/v2";
        RestAssured.enableLoggingOfRequestAndResponseIfValidationFails();
    }

    @Test
    public void atualizarPetExistente() {
        int petId = 1;

        String body = "{\n" +
                "  \"id\": " + petId + ",\n" +
                "  \"category\": {\n" +
                "    \"id\": 1,\n" +
                "    \"name\": \"dog\"\n" +
                "  },\n" +
                "  \"name\": \"Ted\",\n" +
                "  \"photoUrls\": [\"string\"],\n" +
                "  \"tags\": [\n" +
                "    {\"id\": 1, \"name\": \"tag1\"}\n" +
                "  ],\n" +
                "  \"status\": \"available\"\n" +
                "}";

        given()
                .log().uri()
                .log().body()
                .contentType(ContentType.JSON)
                .body(body)
                .when()
                .put("/pet")
                .then()
                .log().status()
                .log().body()
                .statusCode(200)
                .body("id", equalTo(petId))
                .body("name", equalTo("Ted"))
                .body("status", equalTo("available"))
                .body("category.name", equalTo("dog"));
    }

    @Test
    public void atualizarPetInexistente() {
        int petIdInexistente = 3178563;

        Map<String, Object> petAtualizado = new HashMap<>();
        petAtualizado.put("id", petIdInexistente);
        petAtualizado.put("name", "NomeFalso");
        petAtualizado.put("status", "available");

        Response response = given()
                .log().uri()
                .log().body()
                .contentType(ContentType.JSON)
                .body(petAtualizado)
                .when()
                .put("/pet")
                .then()
                .log().status()
                .log().body()
                .extract().response();

        // Mesmo com ID inexistente, a API retorna 200
        assertThat(response.getStatusCode(), equalTo(200));
    }

    @Test
    public void atualizarPetComMetodoIncorreto() {
        int petId = 1;

        Map<String, Object> petAtualizado = new HashMap<>();
        petAtualizado.put("id", petId);
        petAtualizado.put("name", "Ted");
        petAtualizado.put("status", "available");

        given()
                .log().uri()
                .log().body()
                .contentType(ContentType.JSON)
                .body(petAtualizado)
                .when()
                .post("/pet")
                .then()
                .log().status()
                .log().body()
                .statusCode(200); // API da Swagger retorna 200 mesmo com valor incorreto
    }
}
