package test.java;

import io.restassured.RestAssured;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class PesquisarPetsComStatusTest {

    // 🔗 URL base da API
    private static final String BASE_URL = "https://petstore.swagger.io/v2";

    @BeforeAll
    public static void setup() {
        // Configura a URL base globalmente para todos os testes
        RestAssured.baseURI = BASE_URL;
    }

    @Test
    public void testAvailableStatus() {
        given()
                .log().uri() // 🔍 Mostra a URL completa da requisição
                .queryParam("status", "available")
                .when()
                .get("/pet/findByStatus")
                .then()
                .log().status() // 🧾 Mostra o status code da resposta
                .log().body()   // 📦 Mostra o corpo (body) da resposta
                .statusCode(200)
                .body("status", everyItem(equalTo("available")));
    }

    @Test
    public void testPendingStatus() {
        given()
                .log().uri()
                .queryParam("status", "pending")
                .when()
                .get("/pet/findByStatus")
                .then()
                .log().status()
                .log().body()
                .statusCode(200)
                .body("status", everyItem(equalTo("pending")));
    }

    @Test
    public void testSoldStatus() {
        given()
                .log().uri()
                .queryParam("status", "sold")
                .when()
                .get("/pet/findByStatus")
                .then()
                .log().status()
                .log().body()
                .statusCode(200)
                .body("status", everyItem(equalTo("sold")));
    }
}
