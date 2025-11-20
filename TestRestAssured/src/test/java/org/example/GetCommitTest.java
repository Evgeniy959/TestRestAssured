package org.example;

import io.restassured.RestAssured;
import org.apache.http.HttpStatus;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GetCommitTest {

    @BeforeEach
    void setUp() {
    }

    @AfterEach
    void tearDown() {
    }

    @Test
    public void test01() {
        var resp = RestAssured
                .given()
                .log().all()
                .baseUri("https://omdbapi.com")
                //.pathParams("apikey", "5b9b7798", "s", "hulk")
                .queryParams("apikey", "5b9b7798", "s", "hulk")
                .when()
                //.get("/{apikey}/{s}")
                .get("/")
                .then()
                .log().all()
                .extract()
                .asString();
        //.body().as(List.class);
        System.out.println("list size :" + resp.length());
        System.out.println("response :" + resp);
        Assertions.assertEquals(resp.length(), 2142);
        System.out.println("----------------------------------------------------------");
    }

    @Test
    public void test02() {
        var resp = RestAssured
                .given()
                .log().all()
                .baseUri("https://omdbapi.com")
                //.queryParams("apikey", "5b9b7798", "s", "hulk")
                .when()
                .get("/?apikey=5b9b7798&s=hulk")
                //.get("/")
                .then()
                .log().body().statusCode(HttpStatus.SC_OK);
                //.log().body().statusCode(OK);
//        System.out.println("list size :" + resp.length());
//        System.out.println("response :" + resp);
//        Assertions.assertEquals(resp.length(), 2142);
    }
}