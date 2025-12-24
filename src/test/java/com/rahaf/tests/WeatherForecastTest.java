package com.rahaf.tests;

import org.junit.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class WeatherForecastTest {

    @Test
    public void getForecast_shouldReturnCurrentWeatherAndFastResponse() {

        given()
                .queryParam("latitude", 41.0082)
                .queryParam("longitude", 28.9784)
                .queryParam("current_weather", true)
                .queryParam("timezone", "auto")
                .when()
                .get("https://api.open-meteo.com/v1/forecast")
                .then()
                .statusCode(200)
                .body("current_weather", notNullValue())
                .body("current_weather.temperature", notNullValue())
                .time(lessThan(4000L));
    }
}

