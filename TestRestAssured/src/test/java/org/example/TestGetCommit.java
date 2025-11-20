package org.example;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import org.apache.http.HttpStatus;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.List;

import static io.restassured.RestAssured.given;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;

public class TestGetCommit {
    @Test
    public void test01() {
        var resp = given()
                .log().all()
                .baseUri("https://omdbapi.com")
                .get("/?apikey=5b9b7798&s=hulk")
                .then()
                .log().all()
                .extract()
                .response().asString();
                //.body().as(List.class);
        System.out.println("list size :" + resp.length());
        Assertions.assertEquals(resp.length(), 2142);
    }
    @Test
    public void test02() {
                given()
                .log().all()
                .baseUri("https://omdbapi.com")
                .get("/?apikey=5b9b7798&s=hulk")
                .then()
                .log().body()
                .statusCode(HttpStatus.SC_OK).and().assertThat().body("Search[1].Title", equalTo("Hulk"));
        //.body().as(List.class);
//        System.out.println("list size :" + resp.length());
//        Assertions.assertEquals(resp.length(), 2142);
    }
    @Test
    public void test03() {
        var resp = given()
                .log().all()
                .baseUri("https://omdbapi.com")
                .get("/?apikey=5b9b7798&s=hulk")
                .then()
                .log().body()
                .statusCode(HttpStatus.SC_OK).and().body("Search[1].Title", equalTo("Hulk"))
                .extract().response();
        System.out.println("Title : " + resp.getBody().path("Search[1].Title"));
        System.out.println("StatusCode : " + resp.getStatusCode());
//        Assertions.assertEquals(resp.length(), 2142);
    }
    @Test
    public void test04() {
        JsonPath resp = given()
                .log().all()
                .baseUri("https://omdbapi.com")
                .get("/?apikey=5b9b7798&s=hulk")
                .then()
                .log().body()
                .statusCode(HttpStatus.SC_OK).and().assertThat().body("Search[1].Title", equalTo("Hulk"))
                .extract().jsonPath();
//        assertThat(resp.getString("Search[1].Title"))
//                .isEqualTo("Hulk");
        System.out.println("Title : " + resp.getString("Search[1].Title"));
        Assertions.assertEquals(resp.getString("Search[1].Title"), "Hulk");
    }
    @Test
    public void test05() {
        var resp = given()
                .log().all()
                .baseUri("https://omdbapi.com")
                .get("/?apikey=5b9b7798&s=hulk")
                .then()
                .log().all()
                .body(matchesJsonSchemaInClasspath("json-schema-validator.json"));
                /*.extract()
                .response().asString();

        System.out.println("list size :" + resp.length());*/
        //Assertions.assertEquals(resp.length(), 2142);
    }
}
