package main.java.RestAssured;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.json.simple.JSONObject;

public class PostCall {
    public static void main(String[] args) {
        RestAssured.baseURI ="https://jsonplaceholder.typicode.com";
        JSONObject json=new JSONObject();
        json.put("name","Test1");
        json.put("job type","tester");
        json.put("userId",12);

        RestAssured.given()
                .header("Content-Type","application-json")
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON)
                .body(json.toJSONString())
                .when()
                .post("/users")
                .then()
                .statusCode(201)
                .log().all();
    }
}
