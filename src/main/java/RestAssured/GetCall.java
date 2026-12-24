package main.java.RestAssured;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class GetCall {
    public static void main(String[] args) {
        RestAssured.baseURI="https://reqres.in/api/users";

        RestAssured.given()
                .header("Content-Type","JSON")
                .accept(ContentType.JSON)
                .when()
                .get()
                .then()
                .statusCode(200)
                .log().all();
    }
}
