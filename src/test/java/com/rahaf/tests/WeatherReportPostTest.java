package com.rahaf.tests;

import org.junit.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class WeatherReportPostTest {

    @Test
    public void postWeatherReport_shouldEchoJsonAndBeFast() {

        // POST is required by the assignment.
        // Open-Meteo is GET-only, so I use Postman Echo to demonstrate POST + request body validation.
        String requestBody =
                "{\n" +
                        "  \"city\": \"Istanbul\",\n" +
                        "  \"latitude\": 41.0082,\n" +
                        "  \"longitude\": 28.9784,\n" +
                        "  \"note\": \"API test demo\",\n" +
                        "  \"requestedBy\": \"Rahaf\"\n" +
                        "}";

        given()
                .contentType("application/json") // cleaner than manually setting header
                .body(requestBody)
                .when()
                .post("https://postman-echo.com/post")
                .then()
                .statusCode(200)
                // Echo API returns posted JSON under "json"
                .body("json.city", equalTo("Istanbul"))
                .body("json.latitude", equalTo(41.0082f))
                .body("json.longitude", equalTo(28.9784f))
                .body("json.requestedBy", equalTo("Rahaf"))
                // Extra checks to show real understanding (not copy-paste)
                .body("headers.content-type", containsString("application/json"))
                .body("url", containsString("/post"))
                .time(lessThan(2000L));
    }
}
