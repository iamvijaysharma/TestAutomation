package main.java.RestAssured;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import net.minidev.json.parser.JSONParser;
import net.minidev.json.parser.ParseException;
import org.json.simple.JSONObject;

import javax.swing.text.html.parser.Parser;

public class PostCall1 {
    public static void main(String[] args) throws ParseException {
        RestAssured.baseURI ="";
        JSONParser parser=new JSONParser();
        JSONObject json=(JSONObject) parser.parse("TestData/request.json");
        RestAssured.given()
                .header("Content-Type","application-json")
                .contentType(ContentType.JSON)
                .body(json.toJSONString())
                .when()
                .post("/users")
                .then().statusCode(201)
                .log().all();
    }
}
